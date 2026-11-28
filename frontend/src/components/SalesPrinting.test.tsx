import { afterEach, beforeEach, describe, expect, it, vi } from "vitest";
import { render, screen, waitFor } from "@testing-library/react";
import userEvent from "@testing-library/user-event";
import SalesPOS from "./SalesPOS";
import SalesHistory from "./SalesHistory";
import { apiRequest } from "../lib/api";

vi.mock("../lib/api", () => ({ apiRequest: vi.fn() }));

const product = {
    id: 7,
    sku: "BK-007",
    title: "Acceptance Test Book",
    price: 125.5,
    quantity: 8,
};

const savedReceipt = {
    id: 42,
    saleDate: "2026-11-28T12:00:00+05:00",
    customerName: "Test Customer",
    totalAmount: 251,
    cashierName: "Counter Staff",
    items: [{
        productId: 7,
        sku: "BK-007",
        title: "Acceptance Test Book",
        quantity: 2,
        unitPrice: 125.5,
        subtotal: 251,
    }],
};

const printReceipt = vi.fn<() => Promise<boolean>>();

function installDesktopBridge() {
    Object.defineProperty(window, "bmsDesktop", {
        configurable: true,
        value: {
            isDesktop: true,
            electronVersion: "test",
            platform: "win32",
            chooseBackupDestination: vi.fn(),
            chooseBackupFile: vi.fn(),
            printReceipt,
        },
    });
}

beforeEach(() => {
    vi.clearAllMocks();
    vi.spyOn(window, "confirm").mockReturnValue(true);
    vi.mocked(apiRequest).mockImplementation(async (path, options) => {
        if (path === "/api/products") return [product] as never;
        if (path === "/api/sales" && options?.method === "POST") return { id: savedReceipt.id } as never;
        if (path === `/api/sales/${savedReceipt.id}/receipt`) return savedReceipt as never;
        if (path === "/api/sales") return [savedReceipt] as never;
        throw new Error(`Unexpected API request: ${path}`);
    });
    installDesktopBridge();
});

afterEach(() => {
    vi.restoreAllMocks();
    delete window.bmsDesktop;
});

describe("persisted receipt printing", () => {
    it("does not expose a print action for an unsaved POS cart", async () => {
        const user = userEvent.setup();
        render(<SalesPOS />);

        await screen.findByRole("option", { name: /Acceptance Test Book/ });
        await user.selectOptions(screen.getByLabelText("Select Book"), String(product.id));
        await user.click(screen.getByRole("button", { name: /Add to Cart/ }));

        expect(screen.getAllByText("Acceptance Test Book").length).toBeGreaterThanOrEqual(1);
        expect(screen.queryByRole("button", { name: "Print receipt" })).not.toBeInTheDocument();
        expect(printReceipt).not.toHaveBeenCalled();
    });

    it("prints only after checkout returns a persisted sale and saved receipt", async () => {
        const user = userEvent.setup();
        render(<SalesPOS />);

        await screen.findByRole("option", { name: /Acceptance Test Book/ });
        await user.selectOptions(screen.getByLabelText("Select Book"), String(product.id));
        await user.clear(screen.getByLabelText("Quantity"));
        await user.type(screen.getByLabelText("Quantity"), "2");
        await user.click(screen.getByRole("button", { name: /Add to Cart/ }));

        expect(screen.queryByRole("button", { name: "Print receipt" })).not.toBeInTheDocument();

        await user.click(screen.getByRole("button", { name: "Confirm Cash Sale" }));
        expect(await screen.findByText("Saved receipt #42")).toBeInTheDocument();

        await user.click(screen.getByRole("button", { name: "Print receipt" }));

        expect(printReceipt).toHaveBeenCalledTimes(1);
        expect(apiRequest).toHaveBeenCalledWith("/api/sales", expect.objectContaining({ method: "POST" }));
        expect(apiRequest).toHaveBeenCalledWith("/api/sales/42/receipt", { cache: "no-store" });
    });

    it("reports a desktop print failure without submitting a second sale", async () => {
        const user = userEvent.setup();
        printReceipt.mockRejectedValueOnce(new Error("Printer is unavailable."));
        render(<SalesPOS />);

        await screen.findByRole("option", { name: /Acceptance Test Book/ });
        await user.selectOptions(screen.getByLabelText("Select Book"), String(product.id));
        await user.click(screen.getByRole("button", { name: /Add to Cart/ }));
        await user.click(screen.getByRole("button", { name: "Confirm Cash Sale" }));
        await screen.findByText("Saved receipt #42");

        await user.click(screen.getByRole("button", { name: "Print receipt" }));

        expect(await screen.findByRole("alert")).toHaveTextContent("Printer is unavailable.");
        await waitFor(() => expect(apiRequest).toHaveBeenCalledTimes(4)); // products, sale, saved receipt, refreshed products
        expect(printReceipt).toHaveBeenCalledTimes(1);
    });

    it("reports a canceled desktop print result instead of treating it as success", async () => {
        const user = userEvent.setup();
        printReceipt.mockResolvedValueOnce(false);
        render(<SalesPOS />);

        await screen.findByRole("option", { name: /Acceptance Test Book/ });
        await user.selectOptions(screen.getByLabelText("Select Book"), String(product.id));
        await user.click(screen.getByRole("button", { name: /Add to Cart/ }));
        await user.click(screen.getByRole("button", { name: "Confirm Cash Sale" }));
        await screen.findByText("Saved receipt #42");

        await user.click(screen.getByRole("button", { name: "Print receipt" }));

        expect(await screen.findByRole("alert")).toHaveTextContent(
            "Printing was canceled or did not complete.",
        );
        expect(apiRequest).toHaveBeenCalledTimes(4);
        expect(printReceipt).toHaveBeenCalledTimes(1);
    });

    it("prints a selected historical receipt without creating another sale", async () => {
        const user = userEvent.setup();
        render(<SalesHistory />);

        await user.click(await screen.findByRole("button", {
            name: "View saved receipt for sale 42",
        }));
        expect(screen.getByText("Saved Receipt — #42")).toBeInTheDocument();
        expect(screen.getAllByText("Acceptance Test Book")).toHaveLength(2);

        await user.click(screen.getByRole("button", { name: "Print receipt" }));

        await waitFor(() => expect(printReceipt).toHaveBeenCalledTimes(1));
        expect(apiRequest).toHaveBeenCalledTimes(1);
        expect(apiRequest).toHaveBeenCalledWith("/api/sales", { cache: "no-store" });
    });
});
