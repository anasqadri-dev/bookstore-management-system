import { cp, mkdir, readdir, rm } from "node:fs/promises";
import { existsSync } from "node:fs";
import path from "node:path";
import { fileURLToPath } from "node:url";

const projectRoot = path.resolve(
    path.dirname(fileURLToPath(import.meta.url)),
    ".."
);

const nextRoot = path.join(projectRoot, ".next");
const standaloneRoot = path.join(nextRoot, "standalone");
const nestedRoot = path.join(standaloneRoot, "frontend");

if (!existsSync(standaloneRoot)) {
    throw new Error("Next.js standalone directory was not generated.");
}

// Normalize workspace-root output into the expected standalone layout.
if (
    !existsSync(path.join(standaloneRoot, "server.js")) &&
    existsSync(path.join(nestedRoot, "server.js"))
) {
    const entries = await readdir(nestedRoot);

    for (const entry of entries) {
        await cp(
            path.join(nestedRoot, entry),
            path.join(standaloneRoot, entry),
            { recursive: true, force: true }
        );
    }

    await rm(nestedRoot, { recursive: true, force: true });
}

if (!existsSync(path.join(standaloneRoot, "server.js"))) {
    throw new Error(
        "Next.js standalone server.js was not generated in the expected location."
    );
}

// Copy static assets required by the standalone server.
const staticSource = path.join(nextRoot, "static");
const staticTarget = path.join(standaloneRoot, ".next", "static");

await mkdir(path.dirname(staticTarget), { recursive: true });

if (existsSync(staticSource)) {
    await cp(staticSource, staticTarget, {
        recursive: true,
        force: true
    });
}

// Copy public assets when the project has a public directory.
const publicSource = path.join(projectRoot, "public");
const publicTarget = path.join(standaloneRoot, "public");

if (existsSync(publicSource)) {
    await cp(publicSource, publicTarget, {
        recursive: true,
        force: true
    });
}

console.log("Prepared Next.js standalone runtime assets.");
console.log(`Standalone server: ${path.join(standaloneRoot, "server.js")}`);
