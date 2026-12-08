class Solution {
    public int minimumAverageDifference(int[] nums) {
        int[] preAvg = new int[nums.length];
        int[] sufAvg = new int[nums.length];
        long sum = 0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            preAvg[i]=(int)(sum/(i+1));
        }
        sum=0;
        for(int i=nums.length-1;i>=0;i--){
            sum+=nums[i];
            sufAvg[i] = (int)(sum/(nums.length-i));
        }

        /*for(int i=0;i<nums.length;i++){
            System.out.print(preAvg[i]+" ");
            System.out.println(sufAvg[i]);
        }*/
        int min = Integer.MAX_VALUE;
        int id = -1;
        for(int i=0;i<nums.length;i++){
            int crrnt = 0;
            if(i==nums.length-1){
                crrnt = preAvg[i];
            }else{
                crrnt = Math.abs(preAvg[i]-sufAvg[i+1]);
            }
            if(min>crrnt){
                min = crrnt;
                id = i;
            }
        }
        return id;
        
    }
}