public class SalesAnalysis {

    static class BestPeriod {
        final int startIndex;
        final int endIndex;
        final double total;

        BestPeriod(int startIndex, int endIndex, double total) {
            this.startIndex = startIndex;
            this.endIndex = endIndex;
            this.total = total;
        }
    }

    public static void main(String[] args) {
        String[] months = {
            "Jan", "Feb", "Mar", "Apr", "May", "Jun",
            "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"
        };

        double[] salesChange = {
            12, -8, 15, 18, -22, 10,
            14, -5, 20, 8, -25, 6
        };

        BestPeriod best = findBestPeriod(salesChange);
        displayResults(months, best);
    }

    static BestPeriod findBestPeriod(double[] values) {
        int bestStart = 0;
        int bestEnd = 0;
        double bestTotal = values[0];

        for (int start = 0; start < values.length; start++) {
            double runningTotal = 0;

            for (int end = start; end < values.length; end++) {
                runningTotal += values[end];

                if (runningTotal > bestTotal) {
                    bestTotal = runningTotal;
                    bestStart = start;
                    bestEnd = end;
                }
            }
        }

        return new BestPeriod(bestStart, bestEnd, bestTotal);
    }

    static void displayResults(String[] months, BestPeriod best) {
        System.out.println("Sales Analysis");
        System.out.println("-------------------------");
        System.out.println("Start Month: " + months[best.startIndex]);
        System.out.println("End Month:   " + months[best.endIndex]);
        System.out.println("Total Sales Change: " + best.total + " million");
    }
}
