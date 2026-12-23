public class Stock_Price_Single_Buy_Then_Sell_Best_Profit {
    public static void main(String[] args) {

        int[] prices = { 70, 15, 50, 30, 65, 40 };

        int minPrice = prices[0];
        int maxProfit = 0;

        int buy = 0;
        int sell = 0;

        for (int i = 1; i < prices.length; i++) {

            int profit = prices[i] - minPrice;

            if (profit > maxProfit) {
                maxProfit = profit;
                buy = minPrice;
                sell = prices[i];
            }

            if (prices[i] < minPrice) {
                minPrice = prices[i];
            }
        }

        System.out.println("Best Trade Profit: Rs " + maxProfit);
        System.out.println("Buy @ Rs " + buy);
        System.out.println("Sell @ Rs " + sell);
    }
}
