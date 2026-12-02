class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> list = new ArrayList<>();
        List<Integer> sol = new ArrayList<>();
        helper(nums , 0 , list , sol);
        return list;
    }

    public void helper(int [] nums , int i , List<List<Integer>> list , List<Integer> sub){
        if(i > nums.length-1){
            list.add(new ArrayList<>(sub));
            return ;
        }
        sub.add(nums[i]);
        helper(nums , i+1 , list , sub);
        sub.remove(sub.size() - 1);
        helper(nums , i+1 , list , sub);
    }
}
