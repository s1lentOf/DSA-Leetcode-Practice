/*
    To solve this problem I used MinHeap to merge the k sorted Linked Lists. For each User I store a Linked List of Tweets, where
    each Tweet has its datestamp. Additionally, each User stores a Set of their followings. When trying to retreive 10 most recent tweets,
    I just merge the Linked Lists of the current User and their followings using the MinHeap (which sorts the Tweets by their datestamp),
    and then poll the most recent Twee from the MinHeap until the List reaches size 10.
*/

class Tweet {
    int tweetId;
    int userId;
    int datestamp;

    public Tweet(int userId, int tweetId, int datestamp) {
        this.userId = userId;
        this.tweetId = tweetId;
        this.datestamp = datestamp;
    }
}

class User {
    int userId;
    Set<Integer> followings;
    Node tweet;

    public User(int userId) {
        this.userId = userId;
        this.followings = new HashSet<>();
        this.tweet = null;
    }

    public void addTweet(int tweetId, int datestamp) {
        Node temp = new Node(new Tweet(userId, tweetId, datestamp));

        if (tweet != null) {
            temp.next = tweet;
        }

        tweet = temp;
    }
}

class Node {
    Tweet value;
    Node next;

    public Node(Tweet value) {
        this.value = value;
        this.next = null;
    }
}

class Twitter {
    Map<Integer, User> users = new HashMap<>();
    int datestamp = 0;

    public Twitter() {

    }

    public void postTweet(int userId, int tweetId) {
        users.computeIfAbsent(userId, k -> new User(userId)).addTweet(tweetId, datestamp);
        datestamp++;
    }

    public List<Integer> getNewsFeed(int userId) {
        Queue<Node> queue = new PriorityQueue<>((a, b) -> Integer.compare(b.value.datestamp, a.value.datestamp));

        User user = users.computeIfAbsent(userId, k -> new User(userId));
        if (user.tweet != null) queue.add(user.tweet);

        for (Integer currId : user.followings) {
            Node temp = users.computeIfAbsent(currId, k -> new User(currId)).tweet;
            if (temp != null) queue.add(temp);
        }

        List<Integer> feed = new ArrayList<>();

        while (feed.size() < 10 && !queue.isEmpty()) {
            Node mostRecent = queue.poll();

            feed.add(mostRecent.value.tweetId);

            if (mostRecent.next != null) queue.add(mostRecent.next);
        }

        return feed;
    }

    public void follow(int followerId, int followeeId) {
       users.computeIfAbsent(followerId, k -> new User(followerId)).followings.add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        users.computeIfAbsent(followerId, k -> new User(followerId)).followings.remove(followeeId);
    }
}
