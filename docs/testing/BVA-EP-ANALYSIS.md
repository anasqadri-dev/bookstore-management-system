# Boundary Value and Equivalence Partitioning Analysis

**Purpose:** This file explains how test values were chosen for the Bookstore Management System. The limits below were checked against the current SRS and the request-validation code in the repository.

**Status - 29 November 2026:** These are test designs. The values are not marked as passed because the 50 test cases have not been individually executed and recorded.

## 1. Boundary Value Analysis

Boundary Value Analysis means testing values at the edge of an allowed range. For example, when a password must contain at least 8 bytes, test 7, 8 and 9 bytes.

| Input/rule | Below the limit (invalid) | At the limit | Valid value just inside / upper limit | Related cases |
|---|---|---|---|---|
| Product quantity | -1 | 0 is allowed | 1; backend field is Java Integer, maximum 2,147,483,647 | TC-07, TC-13, TC-43 |
| Minimum stock | -1 | 0 is allowed | 1; backend field is Java Integer, maximum 2,147,483,647 | TC-14, TC-15 |
| Sale quantity | 0 or negative | 1 is the minimum sale quantity | Available stock is the maximum that may be sold in one line; stock + 1 must be rejected | TC-18 to TC-22 |
| Quantity compared with stock | Stock + 1 must be rejected | Quantity equal to available stock is allowed | Stock - 1 is allowed when it is at least 1 | TC-19, TC-22 |
| Product price | 0.00 or negative | 0.01 is the minimum | 99,999,999.99 is the largest value allowed by the backend's 8 integer digits and 2 decimal places | TC-07, TC-20, TC-21 |
| SKU length | Empty value | 1 character | Backend accepts up to 100 characters; frontend input currently limits entry to 80 characters | TC-06, TC-07 |
| Product title length | Empty value | 1 character | Backend accepts up to 255 characters | TC-06, TC-07 |
| Author length | Empty value is allowed by the backend request | 0 characters | Backend accepts up to 255 characters | TC-06, TC-07 |
| Username length | Empty after trimming | 1 character | 100 characters; 101 must be rejected | TC-01, TC-02 |
| Admin full name length | Empty after trimming | 1 character | 150 characters; 151 must be rejected | TC-01, TC-02 |
| First-run password | 7 UTF-8 bytes | 8 UTF-8 bytes | 72 UTF-8 bytes; 73 must be rejected | TC-01, TC-02, TC-46 |
| Report dates | Missing, malformed or end date before start date | Same start and end date | A valid date range with end date after start date | TC-33, TC-34, TC-43 |
| Backup file | Missing, invalid or damaged file | A valid application backup | No maximum file size is stated in the SRS; record the size of each test file used | TC-36, TC-37 |
| Daily sales volume | 0 completed sales | 1 completed sale | 200 completed sales in one day is the SRS target; this is a volume target, not a field maximum | TC-41 |
| Interactive response | More than 3,000 ms fails | 3,000 ms meets the target | A result below 3,000 ms meets the target | TC-39 |
| Sale completion time | More than 5,000 ms fails | 5,000 ms meets the target | A result below 5,000 ms meets the target | TC-40 |

### Notes from the current code

- Product SKU has a maximum of 100 characters in the backend request, but the current frontend input uses `maxLength=80`. The UI therefore stops users at 80 even though the API accepts up to 100. This difference should be considered during review.
- The backend allows the author field to be empty, but the current frontend form marks the author field as required. This is another UI/API difference to review.
- Product price must be at least Rs. 0.01 and can contain up to 8 digits before the decimal point and 2 digits after it.
- Quantity and minimum stock are whole numbers and cannot be negative. The backend uses a Java Integer.
- The first Admin password must contain 8 to 72 UTF-8 bytes. This is checked by both the frontend setup form and backend setup service.

## 2. Equivalence Partitioning

Equivalence Partitioning means splitting input into groups that should behave in the same way. At least one example from each group should be tested.

| Input / feature | Valid group | Invalid groups | Related cases |
|---|---|---|---|
| Login | Existing active user with the correct password | Unknown username, wrong password, blank fields, inactive account | TC-01, TC-02 |
| Role access | Admin uses Admin functions; Staff uses allowed Staff functions | Staff tries an Admin function; user is not logged in | TC-03, TC-04, TC-47 |
| SKU | Unique non-empty SKU, up to 100 characters in the API | Empty value, duplicate value, more than 100 characters | TC-06, TC-07 |
| Product title | Non-empty title, up to 255 characters | Empty title, more than 255 characters | TC-06, TC-07 |
| Product author | Empty or up to 255 characters at the API | More than 255 characters | TC-06, TC-07 |
| Price | Positive amount from Rs. 0.01 to Rs. 99,999,999.99, with at most 2 decimal places | Zero, negative, non-numeric, too many digits or decimal places | TC-07, TC-20 |
| Stock and minimum stock | Whole numbers from 0 to 2,147,483,647 | Negative, fractional, non-numeric or outside the supported integer range | TC-07, TC-13 |
| Username | Non-empty username with up to 100 characters after trimming | Blank username or more than 100 characters | TC-01, TC-02 |
| First Admin full name | Non-empty name with up to 150 characters after trimming | Blank name or more than 150 characters | TC-01, TC-02 |
| First Admin password | 8 to 72 UTF-8 bytes | Fewer than 8 bytes or more than 72 bytes | TC-01, TC-02, TC-46 |
| Search | Existing SKU/title or partial match | No result or blank search | TC-11, TC-12 |
| Low stock | Stock is equal to or below minimum stock | Stock is above minimum stock | TC-14, TC-15 |
| Sale cart | One or more available products with valid quantities | Empty cart, unknown product, zero/negative quantity, or quantity above stock | TC-16 to TC-19 |
| Sale calculation | Valid item prices and quantities | Negative price/quantity, invalid number or incorrect total | TC-20, TC-21, TC-42 |
| School | Valid school name and other supported details | Missing required name or invalid data | TC-24, TC-25 |
| School order | Registered school and valid products/quantities | Unknown school, empty order, unavailable item or invalid quantity | TC-26, TC-27 |
| Supplier | Valid supplier details | Missing required details or duplicate values where the system requires uniqueness | TC-30 |
| Purchase order | Existing supplier and valid order lines | Missing supplier, empty order or invalid quantity/state | TC-31, TC-32 |
| Report filter | Valid date range | Malformed date or end date before start date | TC-33, TC-34 |
| Backup | Valid application backup | Damaged file, wrong file type, incomplete file or inaccessible path | TC-36, TC-37 |
| Network mode | Local services are available | Backend unavailable, port conflict or internet disconnected | TC-45 |
| Receipt printing | Saved receipt and available print destination | Unsaved receipt, cancelled dialog, unavailable printer or print failure | TC-23, TC-38 |
| User feedback | Clear success or validation message | Silent failure, confusing message or false success message | TC-02, TC-50 |

## 3. How to use these test values

1. Choose at least one value from every valid and invalid group.
2. For number limits, test below the limit, at the limit and above the limit.
3. Check both the message shown to the user and the saved database value.
4. For money, compare the result with a hand calculation.
5. For stock, confirm that a rejected sale does not reduce stock.
6. Record the test case ID, date, app version, actual result and screenshot or test log.

**Reminder:** These tables describe what should be tested. A case is only Pass after the test is run and evidence is saved.
