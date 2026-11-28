# Boundary Value and Equivalence Partitioning Analysis

This is a design of tests. Limits not explicitly specified in the SRS must be confirmed from implemented request validation/schema before execution; do not invent a maximum.

## 1. Boundary Value Analysis

| Input/rule | Lower boundary | Boundary value | Upper boundary | Related cases |
|---|---|---|---|---|
| Product quantity | 0 / negative | 0 if allowed | Maximum accepted integer, confirm implementation | TC-07, TC-13, TC-43 |
| Minimum stock | 0 | Quantity equals minimum | Quantity one above minimum | TC-14, TC-15 |
| Sale quantity | 0/missing | 1 | Current available stock | TC-18–TC-22 |
| Quantity vs stock | Stock − 1 | Stock exactly | Stock + 1 should reject | TC-19, TC-22 |
| Product price | 0/negative | Smallest valid positive decimal | Largest valid amount from schema | TC-07, TC-20, TC-21 |
| SKU | Empty | Shortest valid value | Longest allowed value from validation | TC-06, TC-07 |
| Username | Empty | Shortest valid value | Maximum accepted length from validation | TC-01, TC-02 |
| First-run password | 7 UTF-8 bytes | 8 UTF-8 bytes | 72 UTF-8 bytes; 73 should reject | TC-01, TC-02, TC-46; confirm current validator |
| Report dates | Missing/malformed | Same start and end date | End date before start date | TC-33, TC-43 |
| Backup file | Missing/invalid/corrupt | Valid SQLite backup | Largest supported test backup | TC-36, TC-37 |
| Sale volume | 0 | 1 | 200 sales/day target | TC-41 |
| Interactive response | 0 ms theoretical | 3,000 ms target | >3,000 ms fails NFR-01 | TC-39 |
| Sale completion | 0 ms theoretical | 5,000 ms target | >5,000 ms fails NFR-02 | TC-40 |

Execution notes: use immediately below, at and above each valid limit where applicable; assert both response and persisted state; use exact decimal comparison; save actual samples and fixture details.

## 2. Equivalence Partitioning

| Input / feature | Valid class | Invalid classes | Related cases |
|---|---|---|---|
| Login | Existing active user with correct password | Unknown username, wrong password, blank fields, inactive account | TC-01, TC-02 |
| Role access | Admin resource by Admin; permitted Staff resource by Staff | Staff Admin route; anonymous protected route | TC-03, TC-04, TC-47 |
| SKU | Unique, nonblank accepted SKU | Empty, duplicate, malformed, over-limit | TC-06, TC-07 |
| Price | Positive decimal inside allowed range | Zero where forbidden, negative, non-numeric, excess precision | TC-07, TC-20 |
| Stock | Non-negative whole number | Negative, fractional, non-numeric, outside supported range | TC-07, TC-13 |
| Search | Existing SKU/title/partial match | No result, blank, malformed query | TC-11, TC-12 |
| Low-stock | Stock at/below minimum | Stock above minimum | TC-14, TC-15 |
| Sale cart | One or more available products/valid quantities | Empty cart, unknown product, zero/negative quantity, above-stock | TC-16–TC-19 |
| Sale calculation | Valid unit price/quantity combinations | Negative price/qty, overflow, inconsistent client total | TC-20, TC-21, TC-42 |
| School | Valid required fields | Missing required name, invalid data | TC-24, TC-25 |
| School order | Registered school and valid items | Unknown school, no lines, unavailable item, invalid quantity | TC-26, TC-27 |
| Supplier | Valid supplier record | Missing/malformed/duplicate where uniqueness applies | TC-30 |
| Purchase order | Existing supplier and valid order lines | Missing supplier, empty order, invalid state/quantity | TC-31, TC-32 |
| Report filter | Valid supported range | Malformed date, reversed range, unsupported filter | TC-33, TC-34 |
| Backup | Valid app backup | Corrupt SQLite file, wrong file type, truncated file, inaccessible path | TC-36, TC-37 |
| Network mode | Local services available offline | Internet disconnected, backend unavailable, port conflict | TC-45 |
| Receipt printing | Saved receipt and available printer | Unsaved receipt, cancellation, unavailable printer/failure | TC-23, TC-38 |
| Feedback | Successful operation and expected validation error | Silent failure, ambiguous message, false success | TC-02, TC-50 |

Select at least one representative value per class. For money, stock, authorization and restore, use additional negative cases. Assert the database after invalid requests to prove rejection.
