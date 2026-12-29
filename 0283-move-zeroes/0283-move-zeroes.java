class Solution {
    public void moveZeroes(int[] nums) {

        // we have anoter soulation 
        int j =0; 
        for(int i=0; i<nums.length;i++){
            if(nums[i]!=0){
                nums[j] = nums[i];
                j++;
            }
        }

        // bakil remaining array lem zero fill karo
       for(;j<nums.length; j++){
            nums[j] = 0;

       }



        // // first we will instlize j =0 
        // int j = 0;

        // // after that traverse the array
        // for(int i=0; i<nums.length; i++){
        //     if(nums[i] != 0){
        //         // swap the j=0 element se ith element
        //         int temp = nums[i];
        //         nums[i] = nums[j];
        //         nums[j] = temp;
                
        //         // increment
        //         j++;
        //      }

        // }
       
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna