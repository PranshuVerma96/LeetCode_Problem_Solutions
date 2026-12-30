class Solution {
    public int removeElement(int[] nums, int val) {
        int j =0;
        for(int i=0; i<nums.length; i++){
            if(nums[i] == val){
                // skip kar do 
                continue;
            }
            else{
                // bara ber nahi he 
                // arr[j] = arr[i] 
                // dal do 
                nums[j] = nums[i];
                j++;
            }
        }
        return j;
    }
}