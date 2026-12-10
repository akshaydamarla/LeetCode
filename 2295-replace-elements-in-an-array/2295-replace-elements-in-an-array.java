class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        List<Integer> list = new ArrayList<>();
        HashMap<Integer,Integer> map = new HashMap<>(); 
        for(int i=0;i<nums.length;i++){
            list.add(nums[i]);
            map.put(nums[i],i);
        }
        for(int i=0;i<operations.length;i++){
            if(map.containsKey(operations[i][0])){
                int id = map.get(operations[i][0]);
                list.set(id,operations[i][1]);
                map.remove(operations[i][0]);
                map.put(operations[i][1],id);
            }
        }
        for(int i=0;i<list.size();i++){
            nums[i]=list.get(i);
        }
        return nums;
    }
}