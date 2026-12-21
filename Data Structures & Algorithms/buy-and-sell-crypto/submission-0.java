class Solution {
    public int maxProfit(int[] prices) {
        Deque<Integer> dq = new LinkedList<>();
        int res=0;
        dq.offerLast(prices[0]);
        for(int i=1; i<prices.length; i++) {
            // poll from last , evict all higher numbers in dq
            while(!dq.isEmpty() && dq.peekLast() >= prices[i])
                dq.pollLast();
            dq.offerLast(prices[i]);
            res = Math.max(res, dq.peekLast()-dq.peekFirst());
        }
        return res;
    }
}
