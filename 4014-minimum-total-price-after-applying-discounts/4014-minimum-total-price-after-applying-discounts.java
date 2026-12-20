class Solution {
    public double minPrice(int[] prices, int[] discounts) {
        double res = 0.0;
        Arrays.sort(prices);
        Arrays.sort(discounts);
        int k = discounts.length-1;
        for(int i=prices.length-1;i>=0;i--){
            double price = prices[i];
            if(k>=0){
                double discount = discounts[k];
                res += (price * (100 - discount) / 100);
                k--;
                //System.out.println(price+" "+discount+" "+res);
            }else{
                res += (double)prices[i];
            }
        }
        return res;
        
    }
}