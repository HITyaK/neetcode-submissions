class Solution {
    List<List<Integer>> list ;
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        list = new ArrayList<>();
        List<Integer> sub = new ArrayList<>();
        helper(nums , target , sub , 0 );
        return list;
    }

    public void helper(int [] nums , int target , List<Integer> sub , int i){
        if(target == 0){
            list.add(new ArrayList<>(sub));
            return;
        }
        if(target < 0 || i >= nums.length ){
            return;
        }
        sub.add(nums[i]);
        helper(nums , target - nums[i] , sub , i);
        sub.remove(sub.size() - 1);
        helper(nums , target , sub , i+1);

    }
}
