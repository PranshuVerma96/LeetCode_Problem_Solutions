class Solution {
    public boolean isPalindrome(String s) {

// first we have to inslize two pointer on the string 
        int first = 0;
        int last = s.length()-1;

        while(first < last){
            char firstChar = Character.toLowerCase(s.charAt(first));
            char lastChar = Character.toLowerCase(s.charAt(last)); 

            // skip digit from left side
            if(!Character.isLetterOrDigit(s.charAt(first))){
                first++;
                continue;
            }
            // skip digit from right side
            if(!Character.isLetterOrDigit(s.charAt(last))){
                last--;
                continue;
            }
            // now I have to compare 
            if(firstChar != lastChar){
                // iska matlab palidrome nahi he 
                // return ho jao
                return false;
            }
            first++;
            last--;

        }

        // ager isa nahi he to return kar do string palindrome he 
        return true;
       
//      // first convert all letter into small to upper case
//      // but we convert all int lower case
        
//     s = s.toLowerCase();
//     // we slove this problem using two pointer 
//     // first we have to convert this string into character array
    
//     char[] arr = s.toCharArray();
    

//     int first = 0;
//     int last = arr.length-1;

//    while (first < last) {

//     // Skip special characters from left
//     while (first < last && !Character.isLetterOrDigit(arr[first])) {
//         first++;
//     }

//     // Skip special characters from right
//     while (first < last && !Character.isLetterOrDigit(arr[last])) {
//         last--;
//     }

//     if(arr[first] != arr[last]){
//         return false;
//     }
//      first++;
//         last--;
//    }
//     // Now compare both characters

//  return true;
}
  

 // Move both pointers
}
    
    

   



// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna