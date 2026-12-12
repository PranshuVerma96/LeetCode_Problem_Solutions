class MyQueue {
    Deque<Integer> str1;
    Deque<Integer> str2;

    public MyQueue() {
        str1 = new ArrayDeque<>();
        str2 = new ArrayDeque<>();

    }
    
    public void push(int x) {
        // we have to follow three step 
        // step1 shipt a;; emelmet into s1 to s2
         while(!str1.isEmpty()){
                str2.push(str1.pop());
            }
    // step2 insert all element in s1
           str1.push(x); 
          
          // step3 shift all element from st2 to s1
        while(!str2.isEmpty()){
            str1.push(str2.pop());
        }
    }
    
    public int pop() {
        return str1.pop();
    }
    
    public int peek() {
        return str1.peek();
        
    }
    
    public boolean empty() {
        return str1.isEmpty();
        
    }
}

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna