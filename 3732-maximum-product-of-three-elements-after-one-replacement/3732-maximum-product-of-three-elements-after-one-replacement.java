class Solution {
    public long maxProduct(int[] nums) {
        long firstMax = 0;
        long secondMax = 0;
        for(int i=0;i<nums.length;i++){
            int ele = Math.abs(nums[i]);
            if(ele>firstMax){
                secondMax = firstMax;
                firstMax = ele;
            }else if(ele>secondMax){
                secondMax = ele;
            }
        }
        return firstMax*secondMax*100_000;
        
    }
}