class Solution {
    //static List<String> res = new ArrayList<>();
    static void generate(List<String> res,int n, char[] c, int open, int close, int i){
        if(i==n){
            res.add(new String(c));
            return;
        }
        if(open < (n/2)){
            c[i] = '(';
            generate(res,n,c,open+1,close,i+1);
        }
        if(close<open){
            c[i] = ')';
            generate(res,n,c,open,close+1,i+1);
        }
    }
    public List<String> generateParenthesis(int n) {
        char[] c = new char[2*n];
        List<String> res = new ArrayList<>();
        generate(res,2*n,c,0,0,0);
        return res;
    }
}