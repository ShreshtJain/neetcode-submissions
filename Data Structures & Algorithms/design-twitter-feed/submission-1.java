class Twitter {
    int tweetCount;

    class Tweet
    {
        int userId;
        int tweetId;
        int count;
        
        Tweet(int userId, int tweetId, int tweetCount)
        {
            this.userId=userId;
            this.tweetId=tweetId;
            this.count=tweetCount;
        }
    }

    Map<Integer,ArrayList<Tweet>> tweetMap;
    Map<Integer,ArrayList<Integer>> followersMap;

    public Twitter() {
        this.tweetMap = new HashMap<Integer, ArrayList<Tweet>>();
        this.followersMap = new HashMap<Integer, ArrayList<Integer>>();
    }
    
    public void postTweet(int userId, int tweetId) {
        Tweet tweet  = new Tweet(userId,tweetId, tweetCount++);
        
        if(!this.tweetMap.containsKey(userId))
        {
            this.tweetMap.put(userId,new ArrayList<Tweet>());
        }
        this.tweetMap.get(userId).add(tweet);
    }
    
    public List<Integer> getNewsFeed(int userId) {
        PriorityQueue<Tweet> pq = new PriorityQueue<Tweet>(Comparator.comparingInt((Tweet tweet) -> tweet.count));

        List<Integer> result = new ArrayList<Integer>();

        if (tweetMap.containsKey(userId)) {
            for (Tweet tweet : tweetMap.get(userId)) {
                pq.offer(tweet);
            if (pq.size() > 10) pq.poll();
            }
        }

    // Followees' tweets
    if (followersMap.containsKey(userId)) {
        for (Integer id : followersMap.get(userId)) {
            if (!tweetMap.containsKey(id)) continue;

            for (Tweet tweet : tweetMap.get(id)) {
                pq.offer(tweet);
                if (pq.size() > 10) pq.poll();
            }
        }
    }

        while(!pq.isEmpty()){
            result.add(pq.poll().tweetId);
        }

        Collections.reverse(result);
        return result;

    }
    
public void follow(int followerId, int followeeId) {
    if (!followersMap.containsKey(followerId)) {
        followersMap.put(followerId, new ArrayList<>());
    }

    if (!followersMap.get(followerId).contains(followeeId)) {
        followersMap.get(followerId).add(followeeId);
    }
}
    
    public void unfollow(int followerId, int followeeId) {
        if (followersMap.containsKey(followerId)) {
            followersMap.get(followerId).remove(Integer.valueOf(followeeId));
        }
    }
}
