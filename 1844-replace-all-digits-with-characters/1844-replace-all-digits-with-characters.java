class Solution {
    public String replaceDigits(String s) {
        StringBuilder res= new StringBuilder("");
        for(int i=0;i<s.length();i++){
            if(Character.isLetter(s.charAt(i))){
                res.append(s.charAt(i));
            }else{
                char c = s.charAt(i-1);
                c+=s.charAt(i)-'0';
                res.append(c);
            }
        }
        return res.toString();
        
    }
}