# Receipt printing

## Supported workflow

1. Complete a cash sale and wait until the backend confirms the sale ID.
2. Load the saved receipt in POS. The print action is available only after a saved receipt has been retrieved from `GET /api/sales/{saleId}/receipt`.
3. Choose the paper layout:
   - **58 mm thermal** for narrow receipt printers.
   - **80 mm thermal** for common wide receipt printers.
   - **A4 / PDF** for a standard-page print or Save as PDF fallback.
4. Select **Print receipt**. In the Electron Windows desktop app, the preload bridge calls the main-process print handler and opens the operating-system print dialog. In a browser development session, the standard browser print dialog is used.
5. Select the configured Windows printer, check the preview and paper size, then confirm.

The print view uses the saved receipt response, including saved item titles, SKUs, quantities, unit-price snapshots, line subtotals, cashier, sale time and backend-confirmed total. It does not read current product prices or create another sale.

## Failure and recovery behavior

- Cancelling the print dialog or closing the preview does not alter the saved sale or stock.
- Printing can be repeated from the saved receipt ID; it does not submit checkout again.
- If no thermal printer is available, choose **A4 / PDF** and use Save as PDF or a standard Windows printer.
- If the receipt is not loaded, retrieve it again by its saved sale ID before printing.
- A print failure is shown in the POS UI; it does not roll back or duplicate the saved sale.

## Test status and limitation

The saved-receipt print workflow, print layouts, cancellation/failure handling and Electron print bridge have automated test coverage in the project CI. The Windows installer was also built successfully.

**The physical printer has not been verified.** No test record confirms output from the actual bookstore thermal printer. Before claiming physical printing acceptance, record the Windows printer model/driver, paper width, print result, legibility, reprint result and cancellation/failure result. The automated tests and A4/PDF fallback do not replace this hardware check.

Related records: [Test Cases](testing/TEST-CASES.md), TC-38; [Test Execution and Defect Report](testing/TEST-EXECUTION-AND-DEFECT-REPORT.md); [Windows Acceptance Checklist](../desktop/WINDOWS-ACCEPTANCE-CHECKLIST.md).
