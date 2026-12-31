class Solution {
    public int[] twoSum(int[] numbers, int target) {

// sab se pile hame ye chiye ki inlize kar arr ko 
        int i = 0;
        int j = numbers.length - 1;

    // check karo right se left
        while (i < j) {
            // sum calculate 
            // int sum = numbers[i] + numbers[j];
            // compare sum if satisfied then return index
            if (numbers[i] + numbers[j] == target) {
                return new int[] { i + 1, j + 1 };

            } else if (numbers[i] + numbers[j] > target) {
                // ager bada ho do j ko small element per lao
                j--;
            } else if(numbers[i] + numbers[j] < target) {
                // ager chota he ho i ko badao 
                i++;
            }
        }
        // ager nahi mila to -1 return kar do 
        return new int[] { -1, -1 };
    }
}