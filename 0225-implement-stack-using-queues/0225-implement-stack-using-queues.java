class MyStack {

    Queue<Integer> q1;
    // Queue<Integer> q2;

    public MyStack() {
        q1 = new LinkedList<>();
        // q2 = new LinkedList<>();

    }

    public void push(int x) {
q1.offer(x);
int n = q1.size()-1;
for(int i=1; i<=n; i++){
    int value = q1.poll();
    q1.offer(value);
}
// ab meri quue reverse order me data kio denote kar rahi he 

        // // step inter into q2 
        // q2.offer(x);
        // // step2 shiffed all element from q1 to q2
        // while (!q1.isEmpty()) {
        //     q2.offer(q1.poll());
        // }
        // // // step 3 q1 , q2
        // // Queue<Integer> temp = q1;
        // // q1 = q2;
        // // q2 = temp;
    }

    public int pop() {
        return q1.poll();

    }

    public int top() {
        return q1.peek();

    }

    public boolean empty() {

        return q1.isEmpty();
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna