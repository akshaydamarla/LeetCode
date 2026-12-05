class Solution {
    static int mod = 12345;
    public int[][] constructProductMatrix(int[][] grid) {
        int[] temp = new int[grid.length*(grid[0].length)];
        int k=0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                temp[k++]=grid[i][j];
            }
        }
        long[] pre = new long[temp.length];
        long[] suf = new long[temp.length];
        pre[0] = temp[0]%mod;
        for(int i=1;i<temp.length;i++){
            pre[i] = (pre[i-1] * temp[i])%mod;
        }
        suf[temp.length-1] = temp[temp.length-1]%mod;
        for(int i=temp.length-2;i>=0;i--){
            suf[i]=(suf[i+1]*temp[i])%mod;
        }
        /*for(int i=0;i<temp.length;i++){
            System.out.print(pre[i]+" ");
            System.out.print(temp[i]+" ");
            System.out.println(suf[i]+" ");
        }*/
        int[] res = new int[temp.length];
        res[0] = (int)suf[1];
        for(int i=1;i<temp.length-1;i++){
            res[i]=(int)(pre[i-1] * suf[i+1])%mod;
        }
        res[temp.length-1]=(int)pre[temp.length-2];

        int[][] p = new int[grid.length][grid[0].length];
        k=0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                p[i][j] = res[k++];
            }
        }
        return p;
        
    }
}