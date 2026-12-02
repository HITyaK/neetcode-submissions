class Solution {
    public int jump(int[] nums) {
        int sol = 0;
        int i=0,j=0;
        while(j <nums.length-1){
            int far = 0;
            for(int k=i ; k<=j ; k++){
                far = Math.max(far , k + nums[k]);
            }
            i = j+1;
            j = far;
            sol++; 
        }
        return sol;
    }
}
