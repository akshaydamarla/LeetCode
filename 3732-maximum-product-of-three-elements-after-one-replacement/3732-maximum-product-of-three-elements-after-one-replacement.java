class Solution {
    public long maxProduct(int[] nums) {
        int firstMax = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;
        boolean current = false;
        boolean firstNeg = false, secondNeg = false;
        for(int i=0;i<nums.length;i++){
            int ele = nums[i];
            if(ele<0){
                ele*=-1;
                current = true;
            }
            if(ele>firstMax){
                if(firstNeg){
                    secondNeg = true;
                    firstNeg = false;
                }
                secondMax = firstMax;
                if(current){
                    firstNeg = true;
                    current = false;
                }
                firstMax = ele;
            }else if(ele<=firstMax&&ele>secondMax){
                secondMax = ele;
                if(current){
                    secondNeg = true;
                    current = false;
                }
            }
        }
        long product = 1;
        product*=firstMax;
        product*=secondMax;
        if(firstNeg){
            product*=-1;
        }
        if(secondNeg){
            product*=-1;
        }
        if(product<0){
            product*=(-100000);
        }else{
            product*=(100000);
        }
        return product;
        
    }
}