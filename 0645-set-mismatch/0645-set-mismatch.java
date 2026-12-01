class Solution {
    public int[] findErrorNums(int[] nums) {
        int dup=0,mis=0;
        int n = nums.length;
        int[] a = new int[2];
        a[0]=a[1]=0;
        HashSet<Integer> h = new HashSet<>();
        for(int i=0;i<n;i++){
            if(h.contains(nums[i])){
                dup=nums[i];
            }else if(!h.contains(nums[i])){
                h.add(nums[i]);
            }
        }
        int f=1;
        for(int i=0;i<n;i++){
            if(!h.contains(f++)){
                mis=f-1;
            }
        }
        a[0]=dup;
        a[1]=mis;
        return a;
        
    }
}