class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map = new HashMap<>(); 
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int[] o:operations){
            int id = map.get(o[0]);
            nums[id] = o[1];
            map.put(o[1],id);
        }
        return nums;
    }
}