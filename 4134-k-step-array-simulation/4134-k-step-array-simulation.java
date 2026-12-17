class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int n=nums.length;
        int[] result= Arrays.copyOf(nums,n);
        int updated[]=new int[n];
        for(int i=0;i<k;i++){
            Arrays.fill(updated,0);
            for(int j=0;j<n;j++){
                updated[j]=result[j];
                if(j!=0){
                    if(result[j]>result[j-1]){
                        updated[j]=updated[j]+1;
                    }
                }
                if(j!=n-1){
                    if(result[j]<=result[j+1]){
                        updated[j]=updated[j]-1;
                    }
                }
            }
            result=Arrays.copyOf(updated,n);
        }
        return result;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna