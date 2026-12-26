class Solution {
    public boolean isPalindrome(String s) {
     // first convert all letter into small to upper case
     // but we convert all int lower case
        
    s = s.toLowerCase();
    // we slove this problem using two pointer 
    // first we have to convert this string into character array
    
    char[] arr = s.toCharArray();
    

    int first = 0;
    int last = arr.length-1;

   while (first < last) {

    // Skip special characters from left
    while (first < last && !Character.isLetterOrDigit(arr[first])) {
        first++;
    }

    // Skip special characters from right
    while (first < last && !Character.isLetterOrDigit(arr[last])) {
        last--;
    }

    if(arr[first] != arr[last]){
        return false;
    }
     first++;
        last--;
   }
    // Now compare both characters

 return true;
}
  

 // Move both pointers
}
    
    

   



// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna