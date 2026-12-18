class Solution {
    public int firstMatchingIndex(String s) {
        for(int i=0;i<=s.length()/2;i++){
            if(s.charAt(i)==s.charAt(s.length()-i-1)){
                return i;
            }
        }
        return -1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna