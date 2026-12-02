class Solution {
    public int hIndex(int[] citations) {
        int[] temp = new int[citations.length+1];
        for(int i=0;i<citations.length;i++){
            if(citations[i]>=citations.length){
                temp[citations.length]++;
            }else{
                temp[citations[i]]++;
            }
        }
        int cnt = 0;
        for(int i=citations.length;i>=0;i--){
            cnt+=temp[i];
            if(cnt>=i){
                return i;
            }
            
        }
        return 0;
    }
}