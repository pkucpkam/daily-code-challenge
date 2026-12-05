class Solution {
    public int maxProfit(int[] prices, int fee) {
        // cash: lợi nhuận tối đa khi KHÔNG giữ cổ phiếu vào cuối ngày
        // hold: lợi nhuận tối đa khi ĐANG giữ 1 cổ phiếu vào cuối ngày
        int cash = 0;
        int hold = -prices[0];

        for (int i = 1; i < prices.length; i++) {
            int nextCash = Math.max(cash, hold + prices[i] - fee);
            int nextHold = Math.max(hold, cash - prices[i]);
            cash = nextCash;
            hold = nextHold;
        }

        return cash;
    }
}
