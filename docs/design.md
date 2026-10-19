# Design – Sales Analysis

## Problem Description
The company has 12 months of sales change (USD millions) compared with last year.
Positive means sales went up, negative means they went down. The program finds the
consecutive group of months with the highest combined change.

- **Input:** month names and sales values stored in arrays.
- **Output:** start month, end month, and the maximum total.
- **Rules:** months must be next to each other; ties keep the first period found; if all values are negative, the answer is the single highest value.

## Data Design
- `String[] months` holds the month names.
- `double[] salesChange` holds the sales values.
- The arrays are parallel: `months[2]` is "Mar" and `salesChange[2]` is its value, so one index links them.

Variables:
- `start`, `end` – loop indices for the period being tried
- `runningTotal` – sum of the values from `start` to `end`
- `bestTotal` – highest total found so far
- `bestStart`, `bestEnd` – indices of the best period

When `runningTotal > bestTotal`, I copy `start`, `end` and the total into the best variables.

**Ties:** I use `>` (not `>=`), so an equal total never replaces the first one found.

**All negative:** `bestTotal` starts as the first value and one-month periods are checked, so the highest single value wins.

## Program Organization
- `main` – creates the arrays, calls the search, then displays results
- `findBestPeriod` – tries every start/end pair and returns the best start, end and total
- `displayResults` – prints the start month, end month and total

## Program Flow
Start → Create arrays → Try each start → Add values up to each end → Compare with best → Update best if higher → Display results → End
