class Solution {
    private int[] output;
    public int[] productExceptSelf(int[] nums) {
        int n=nums.length;
        output = new int[n];
        for(int i=0;i<n;i++){
            if(i==0){
                output[i]=1;
                continue;
            }
            output[i]=output[i-1]*nums[i-1];
        }
        int suffix=1;
        for(int i=n-1;i>=0;i--){
            output[i]*=suffix;
            suffix*=nums[i];
        }
        return output;
    }
}  
