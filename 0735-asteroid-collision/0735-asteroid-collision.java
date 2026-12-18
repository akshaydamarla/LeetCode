class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<asteroids.length;i++){
            int curr = asteroids[i];
            boolean toAdd = true;
            while(!st.isEmpty()&&st.peek()>0&&curr<0){
                    if(st.peek()+curr==0){
                       st.pop();
                       toAdd = false;
                       break;
                    }else if(st.peek()<Math.abs(curr)){
                        st.pop();
                    }else{
                        toAdd = false;
                        break;
                    }
                }
                if(toAdd)
                    st.push(curr);
        }
        int[] res = new int[st.size()];
        for(int i=st.size()-1;i>=0;i--){
            res[i]=st.pop();
        }
        return res;
    }
}