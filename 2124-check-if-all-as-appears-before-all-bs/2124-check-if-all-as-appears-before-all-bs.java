class Solution {
    public boolean checkString(String s) {
        int temp=0;
        for(int i=0;i<s.length();i++){
            if(temp==0 && s.charAt(i)=='b'){
                temp=1;
            }
            if(temp==1 && s.charAt(i)=='a'){
                return false;
            }
        }
        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna