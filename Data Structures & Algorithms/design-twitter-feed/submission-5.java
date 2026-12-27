class Twitter {

    int time;
    Map<Integer, Set<Integer>> followees;
    Map<Integer, Tweet> tweets;

    public Twitter() {
        time = 0;
        followees = new HashMap<>();
        tweets = new HashMap<>();

    }
    
    public void postTweet(int userId, int tweetId) {
        Tweet tweet = new Tweet(tweetId, time++);
        tweet.next = tweets.get(userId);
        tweets.put(userId, tweet);
    }
    
    public List<Integer> getNewsFeed(int userId) {
        List<Integer> ans = new ArrayList<>();
        PriorityQueue<Tweet> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(b.time, a.time)
        );

        if(tweets.containsKey(userId)) {
            pq.offer(tweets.get(userId));
        }
        if(followees.containsKey(userId)) {
            for(int followee: followees.get(userId)) {
                pq.offer(tweets.get(followee));
            }
        }

        while(!pq.isEmpty() && ans.size() < 10) {
            Tweet curr = pq.poll();
            ans.add(curr.tweetId);
            if(curr.next != null) {
                pq.offer(curr.next);
            }
        }

        return ans;
    }
    
    public void follow(int followerId, int followeeId) {
        followees.computeIfAbsent(followerId, k -> new HashSet<>()).add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        followees.get(followerId).remove(followeeId);
    }

    class Tweet {
        int tweetId;
        int time;
        Tweet next;

        Tweet(int tweetId, int time) {
            this.tweetId = tweetId;
            this.time = time;
        }
    }
}
