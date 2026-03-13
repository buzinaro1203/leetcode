public class BestTimeToSellAndBuy {
  public static void main(String[] args) {

    int[] prices = { 1, 2, 4, 2, 5, 7, 2, 4, 9, 0, 9 };
    System.out.println(maxProfit(prices));
  }

  public static int maxProfit(int[] prices) {
    int profit = 0;
    int sell = 1;
    int buy = 0;

    while (sell < prices.length) {
      if (prices[sell] - prices[buy] > profit) {
        profit = prices[sell] - prices[buy];

      }
      if (prices[buy] >= prices[sell]) {
        buy = sell;
      }
      sell++;

    }

    return profit;
  }
}
