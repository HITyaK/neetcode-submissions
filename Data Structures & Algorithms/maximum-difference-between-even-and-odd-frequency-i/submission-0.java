class Solution {
    public int maxDifference(String s) {
        Map<Character , Integer> map = new HashMap<>();
        for(char ch : s.toCharArray()){
            map.put( ch , map.getOrDefault(ch , 0)+1);
        }
        int maxV = 0;
        int minV = s.length();
        for(int freq : map.values()){
            if(freq % 2 != 0){
                maxV = Math.max(maxV , freq);
            }
            else{
                minV = Math.min(minV , freq);
            }
        }
        return maxV - minV ;
    }
}