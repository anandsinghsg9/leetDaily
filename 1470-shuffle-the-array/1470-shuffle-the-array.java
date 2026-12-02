class Solution {
    public int[] shuffle(int[] nums, int n) {
        int [] result=new int[nums.length];
        int x=0;
        for(int i=0;i<(nums.length/2);i++){
            result[x++]=nums[i];
            result[x++]=nums[n+i];
        }
        return result;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna