class Solution {
    public String replaceDigits(String s) {
        StringBuilder result=new StringBuilder(s);
        for(int i=0;i<s.length()-1;i=i+2){
            result.setCharAt(i + 1, (char) (s.charAt(i) + (s.charAt(i + 1) - '0')));
        }
        return result.toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna