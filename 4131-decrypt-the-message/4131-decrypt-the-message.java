class Solution {
    public String decryptMessage(String s) {
        String[] mess = s.split(" ");
        StringBuilder res = new StringBuilder("");
        for(int i=0;i<mess.length;i++){
            int shift = Integer.parseInt(mess[i].substring(mess[i].indexOf('#')+1));
            //System.out.println(shift);
            String temp = mess[i].substring(0,mess[i].indexOf('#'));
            for(int j=0;j<temp.length();j++){
                char c = temp.charAt(j);
                int val = c - 'a';
                val-=shift;
                val%=26;
                val+=26;
                val%=26;
                val+='a';
                //System.out.println((char)val);
                res.append((char)val);
            }
            res.append(" ");
        }
        return res.toString().trim();
        
    }
}