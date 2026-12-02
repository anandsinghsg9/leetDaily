class Solution {
    public int[] getConcatenation(int[] nums) {
        int n=nums.length;
        int [] output=new int[2*n];
        for(int i=0;i<nums.length;i++){
            output[i]=nums[i];
            output[n+i]=nums[i];
        }
        return output;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna