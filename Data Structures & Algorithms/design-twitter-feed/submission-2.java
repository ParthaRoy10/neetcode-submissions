class Twitter {

    int timestamp;
    Map<Integer, Set<Integer>> flMap;
    Map<Integer, List<int[]>> twtMap;

    public Twitter() {
        timestamp = 0;
        flMap = new HashMap<>();
        twtMap = new HashMap<>();
    }
    
    public void postTweet(int userId, int tweetId) {
        twtMap.putIfAbsent(userId, new ArrayList<>());
        twtMap.get(userId).add(new int[]{timestamp++, tweetId});
    }
    
    public List<Integer> getNewsFeed(int userId) {
        List<Integer> feed = new ArrayList<>(); 
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> b[0] - a[0]
        );

        Set<Integer> users = new HashSet<>();
        users.add(userId);
        if (flMap.containsKey(userId)) {
            users.addAll(flMap.get(userId));
        }

        for (int id : users) {
            List<int[]> tweets = twtMap.get(id);
            if (tweets != null && !tweets.isEmpty()) {
                int lastIdx = tweets.size() - 1;
                int[] latestTweet = tweets.get(lastIdx);
                pq.offer(new int[]{latestTweet[0], latestTweet[1], id, lastIdx});
            }
        }

        while (!pq.isEmpty() && feed.size() < 10) {
            int[] curr = pq.poll(); 
            feed.add(curr[1]);

            int authorId = curr[2];
            int idx = curr[3];

            if (idx > 0) {
                int[] nextTweet = twtMap.get(authorId).get(idx - 1);
                pq.offer(new int[]{nextTweet[0], nextTweet[1], authorId, idx - 1});
            }
        }

        return feed;
    }
    
    public void follow(int followerId, int followeeId) {
        if (followerId == followeeId) return;
        flMap.putIfAbsent(followerId, new HashSet<>());
        flMap.get(followerId).add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        if (flMap.containsKey(followerId)) {
            flMap.get(followerId).remove(followeeId);
        }
    }
}
