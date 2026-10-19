# Pseudocode – Sales Analysis

```
months <- list of month names
salesChange <- list of sales values

best <- FIND_BEST_PERIOD(salesChange)
DISPLAY_RESULTS(months, best)


FUNCTION FIND_BEST_PERIOD(values)
    bestTotal <- first value
    bestStart <- 0
    bestEnd   <- 0

    FOR each start position in values
        runningTotal <- 0

        FOR each end position from start to the last position
            add the value at end to runningTotal

            IF runningTotal is greater than bestTotal THEN
                bestTotal <- runningTotal
                bestStart <- start
                bestEnd   <- end
            END IF
        END FOR
    END FOR

    RETURN bestStart, bestEnd, bestTotal


FUNCTION DISPLAY_RESULTS(months, best)
    PRINT "Sales Analysis"
    PRINT the month name at the best start position
    PRINT the month name at the best end position
    PRINT the best total
```

**Notes**
- The outer loop picks the start; the inner loop extends the end, so every period is consecutive.
- "Greater than" (not "greater or equal") keeps the first period when there is a tie.
- The inner loop begins at the start position, so one-month periods are checked (this covers all-negative data).
