class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> dq = new ArrayDeque<>();
        int n = nums.length;

        int[] ans = new int[n - k + 1];
        int ansIndex = 0;

        // store indexes in dq not values
        // step1 : process first k size window
        for (int i = 0; i < k; i++) {
            int element = nums[i];
            // insert kar ne se phle check karo dq me , right to left direction me 
            // kahie koi number aisa toh nahi jo mushje cota ho 
            // agar isa he to ise number ko pop kar do jo mughe chothe he 
            // isae ye hota k dq me current window ka maximun hmseha qp k front me milega 

            while (!dq.isEmpty() && nums[dq.peekLast()] < element) {
                dq.pollLast();
            }
            // baki cureent ko insert kar do 
            dq.offerLast(i);

        }
        // find answer for first window
        ans[ansIndex] = nums[dq.peekFirst()];
        ansIndex++;
        // step2 : process window -> remove , addtion , find ans 

        for (int i = k; i < nums.length; i++) {
            // remove 
            while (!dq.isEmpty() && dq.peekFirst() <= i - k) {
                dq.pollFirst();
            }
            // addtion

            while (!dq.isEmpty() && nums[dq.peekLast()] <= nums[i]) {
                dq.pollLast();
            }
            // baki cureent ko insert kar do 
            dq.offerLast(i);

            // find answer bala step 
            ans[ansIndex] = nums[dq.peekFirst()];
            ansIndex++;
        }

    // return ans
    return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna