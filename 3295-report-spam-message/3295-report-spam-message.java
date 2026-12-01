class Solution {
    public boolean reportSpam(String[] message, String[] bannedWords) {
        HashSet<String> banned = new HashSet<>();
        for(String s:bannedWords){
            banned.add(s);
        }
        int cnt = 0;
        for(String s:message){
            if(banned.contains(s)){
                cnt++;
                if(cnt==2){
                    return true;
                }
            }
        }
        return false;
        
    }
}