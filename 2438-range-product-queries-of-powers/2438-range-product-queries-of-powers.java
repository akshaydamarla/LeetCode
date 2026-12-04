class Solution {
    static int mod = 1000000007;
    public int[] productQueries(int n, int[][] queries) {
        List<Integer> powers = new ArrayList<>();
        int t = 1;
        while(n>0){
            if((n&1)==1){
                powers.add(t);
            }
            n=n>>1;
            t=t<<1;
        }
        //System.out.println(powers);
        int[] answers = new int[queries.length];
        for(int i=0;i<queries.length;i++){
            int left = queries[i][0];
            int right = queries[i][1];
            long ans = 1;
            for(int j=left;j<=right;j++){
                ans=((ans%mod)*(powers.get(j)%mod))%mod;
            }
            answers[i]=(int)ans;
        }
        return answers;
        
        
    }
}