# Test Plan – Sales Analysis

Indices start at 0. All tests were run with `SalesAnalysisTest.java`.

| # | Test | Input | Expected | Actual | Result |
|---|---|---|---|---|---|
| 1 | Provided data | {12,-8,15,18,-22,10,14,-5,20,8,-25,6} | Jan–Oct (0..9), total 62 | 0..9, total 62 | Pass |
| 2 | Single month best | {-5, 3, -10, 20, -30, 4} | 3..3, total 20 | 3..3, total 20 | Pass |
| 3 | All negative | {-8,-3,-10,-6} | 1..1, total -3 | 1..1, total -3 | Pass |
| 4 | Best starts at first | {10, 8, -20, 2} | 0..1, total 18 | 0..1, total 18 | Pass |
| 5 | Best ends at last | {-10, 5, -2, 9, 4} | 1..4, total 16 | 1..4, total 16 | Pass |
| 6 | Tie | {5, -5, 5} | First found: 0..0, total 5 | 0..0, total 5 | Pass |
| 7 | One element | {15} | 0..0, total 15 | 0..0, total 15 | Pass |
| 8 | Decimals | {1.5, -0.5, 2.25, -9} | 0..2, total 3.25 | 0..2, total 3.25 | Pass |

**Fixes:** All tests passed on the first run, so no changes were needed.
