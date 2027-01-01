class Solution {
    public int[] sortedSquares(int[] nums) {

        // initialize two pointers
        int start = 0;
        int end = nums.length-1;

        // pointer to fill the result arry from right to left
        int k = nums.length-1;
       int[] arr = new int[nums.length];

       for(int i=0;i<nums.length; i++){
        // calcluate the squre of left and right element
            int squareOfLeft = nums[start] * nums[start];
            int squareOfRight = nums[end] * nums[end];

            //if right square is greater 
            if(squareOfLeft < squareOfRight){
                // store the larger square at the current location 
                arr[k] = squareOfRight;
                k--;
                end--;

            }
            else{
                arr[k] = squareOfLeft;
                start++;
                k--;
            }
            
       }
       return arr;

    // //    Arrays.sort(nums);

    //     for(int i=0; i<nums.length; i++){
    //        nums[i] = nums[i] * nums[i];
    //     }
    //        Arrays.sort(nums);
    // return nums;
     
    }
}