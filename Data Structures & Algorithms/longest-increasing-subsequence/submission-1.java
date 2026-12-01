class Solution {
    public int lengthOfLIS(int[] nums) {
        int dp [] = new int[nums.length];
        Arrays.fill(dp , 1);

        for(int i=nums.length-1 ; i>=0 ;i--){
            for(int j=i ; j<nums.length ; j++){
                if(nums[i] < nums[j]){
                    dp[i] = Math.max(dp[i] , dp[j]+1 );
                }
            }
        }
        
        int sol = 0;
        for(int res : dp){
            sol = Math.max(sol , res);
        }
        return sol;
    }
}
