# java-sales-analysis

A Java program that finds the consecutive months with the highest combined sales change. It stores months and sales values in parallel arrays and checks every consecutive period using nested loops.

## Compile and Run
```
javac -d out src/*.java
java -cp out SalesAnalysis
java -cp out SalesAnalysisTest
```

## Output
```
Sales Analysis
-------------------------
Start Month: Jan
End Month:   Oct
Total Sales Change: 62.0 million
```

## Limitations
- Data is hard-coded in `main` (no user or file input).
- Assumes at least one value and arrays of equal length.

## Video Explanation
https://www.youtube.com/watch?v=STQFyhKk6Ho
