class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int max = Integer.MIN_VALUE;
        int ans = 0;
        for(int num:nums){
            map.put(num, map.getOrDefault(num,0)+1);
            if(max<map.get(num)){
                max = map.get(num);
                ans = num;
            }
        }
        return ans;
    }
}