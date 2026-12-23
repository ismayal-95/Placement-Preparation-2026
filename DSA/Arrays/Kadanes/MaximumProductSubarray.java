https://leetcode.com/problems/maximum-product-subarray/description/

class Solution {
    public int maxProduct(int[] nums) {
        int minProd=nums[0],maxProd=nums[0],result=nums[0] ;
        for(int i=1;i<nums.length;i++){
            int prevMax=maxProd;
            int prevMin=minProd;
            maxProd=Math.max(nums[i],Math.max(prevMax*nums[i],prevMin*nums[i]));
            minProd=Math.min(nums[i],Math.min(prevMax*nums[i],prevMin*nums[i]));
            if(maxProd>result)
                result=maxProd;
        }
        return result;
        
    }
}