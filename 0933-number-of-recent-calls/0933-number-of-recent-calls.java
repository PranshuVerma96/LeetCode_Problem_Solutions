class RecentCounter {
    Deque<Integer> q;

    public RecentCounter() {
        q = new ArrayDeque<>();

    }
    public int ping(int t) {
        // step1 : record the request in q;
        q.offer(t);

        // step2 : remove invalid req and return the total valid resquest in the range 
        // removal
        while (!q.isEmpty() && q.peek() < t - 3000) {
            // invalid request found 
            q.poll();
        }
        // ab queue me sirf valid request bachi he 
        // total no of request in the range = total req in q
        return q.size();
    }

}

/**
 * Your RecentCounter object will be instantiated and called as such:
 * RecentCounter obj = new RecentCounter();
 * int param_1 = obj.ping(t);
 */

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna