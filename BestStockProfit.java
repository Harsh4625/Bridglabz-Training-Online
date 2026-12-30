package Day7;

public class BestStockProfit {
    public static void main(String[] args) {
        int[] prices = {70, 15, 50, 30, 65, 40};
        int minPrice = prices[0];
        int buyPrice = prices[0];
        int sellPrice = prices[0];
        int bestProfit = 0;

        for (int i = 1; i < prices.length; i++) {
            if (prices[i] < minPrice) {
                minPrice = prices[i];
            }

            int profit = prices[i] - minPrice;

            if (profit > bestProfit) {
                bestProfit = profit;
                buyPrice = minPrice;
                sellPrice = prices[i];
            }
        }
        System.out.println("Best Trade Profit: Rs " + bestProfit + " (Buy @ Rs " + buyPrice + ", Sell @ Rs " + sellPrice + ")");
    }
}
