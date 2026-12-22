class Solution {
    public int maxEqualAdjacentPairs(int[] nums) {
        int ba = 0;
        int gain = 0;
        HashMap<String,Integer> map  = new HashMap<>();
        for(int i=1;i<nums.length;i++){
            int a = nums[i - 1];
            int b = nums[i];
            if(a==b){
                ba++;
            }else{
                int s = Math.min(a,b);
                int l = Math.max(a,b);
                String k = s + "*" + l;

                map.put(k, map.getOrDefault(k,0)+1);
                gain = Math.max(gain,map.get(k));
                
            }
        }
        return ba + gain;
        
    }
}