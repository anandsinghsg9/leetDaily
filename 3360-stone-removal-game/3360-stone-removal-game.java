class Solution {
    public boolean canAliceWin(int n) {
        int result=0;
        int remove=10;
        int chance=0;
        while(n>0){
            n-=remove;
            remove--;
            if(n>=0){
                chance++;
            }
        }
        if(chance%2!=0){
            return true;
        }
        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna