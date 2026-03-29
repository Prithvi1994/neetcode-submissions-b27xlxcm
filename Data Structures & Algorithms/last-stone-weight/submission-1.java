class Solution {
    public int lastStoneWeight(int[] stones) {
        int n = stones.length;
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> (b-a));

        for(int i=0; i<n; i++) {
            pq.offer(stones[i]);
        }

        while(pq.size() >= 2) {
            int hi = pq.poll();
            int se_hi = pq.poll();

            if(hi > se_hi) 
                pq.offer(hi-se_hi);
        }

        return pq.size() == 1 ? pq.poll() : 0;
    }
}
