class Solution {
    public int minimumBuckets(String hamsters) {
        int cnt = 0;
        char[] c = hamsters.toCharArray();
        for(int i=0;i<hamsters.length()-2;i++){
            if(hamsters.charAt(i)=='H'&&hamsters.charAt(i+1)=='H'&&hamsters.charAt(i+2)=='H'){
                return -1;
            }
        }
        for(int i=0;i<c.length;i++){
            if(c[i]=='H'){
                if(i>0&&c[i-1]=='B'){
                    continue;
                }else if(i<c.length-1&&c[i+1]=='.'){
                    c[i+1]='B';
                    cnt++;
                }else if(i>0&&c[i-1]=='.'){
                    c[i-1]='B';
                    cnt++;
                }else{
                    return -1;
                }
            }
        }



        return cnt;
    }
}