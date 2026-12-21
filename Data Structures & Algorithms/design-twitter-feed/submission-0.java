class Twitter {
    private int time;
    private Map<Integer, Set<Integer>> followMap;     // followerId -> set of followeeIds
    private Map<Integer, List<int[]>> tweetMap;       // userId -> list of {time, tweetId}

    public Twitter() {
        time = 0;
        followMap = new HashMap<>();
        tweetMap = new HashMap<>();
    }

    public void postTweet(int userId, int tweetId) {
        // tweetMap.putIfAbsent(userId, new ArrayList<>());
        tweetMap.put(userId, tweetMap.getOrDefault(userId, new ArrayList<>()));
        tweetMap.get(userId).add(new int[]{time++, tweetId});
    }

    public List<Integer> getNewsFeed(int userId) {
        List<Integer> feed = new ArrayList<>();
        
        // Max-Heap ordered by time (descending): {time, tweetId, userId, index}
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> b[0] - a[0]);

        // Gather all users whose tweets matter (self + followees)
        Set<Integer> users = new HashSet<>(followMap.getOrDefault(userId, new HashSet<>()));
        users.add(userId);

        // Push the most recent tweet from each user into the heap
        for (int u : users) {
            List<int[]> tweets = tweetMap.get(u);
            if (tweets != null && !tweets.isEmpty()) {
                int lastIdx = tweets.size() - 1;
                int[] latest = tweets.get(lastIdx);
                maxHeap.offer(new int[]{latest[0], latest[1], u, lastIdx});
            }
        }

        // Pop up to 10 most recent tweets
        while (!maxHeap.isEmpty() && feed.size() < 10) {
            int[] curr = maxHeap.poll();
            int tweetId = curr[1];
            int u = curr[2];
            int idx = curr[3];

            feed.add(tweetId);

            // If this user has an older tweet, push it into the heap
            if (idx > 0) {
                int[] prev = tweetMap.get(u).get(idx - 1);
                maxHeap.offer(new int[]{prev[0], prev[1], u, idx - 1});
            }
        }

        return feed;
    }

    public void follow(int followerId, int followeeId) {
        if (followerId == followeeId) return;
        followMap.putIfAbsent(followerId, new HashSet<>());
        followMap.get(followerId).add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        if (followMap.containsKey(followerId)) {
            followMap.get(followerId).remove(followeeId);
        }
    }
}