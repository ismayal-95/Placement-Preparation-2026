https://leetcode.com/problems/subarray-sum-equals-k/description/

class Solution {
    public int subarraySum(int[] nums, int k) {
        // int left=0,right=0,count=0;
        // long sum=nums[0];
        // int n=nums.length;
        // while(right<n){
        //     while(left<=right && sum>k && n>1){
        //         sum-=nums[left];
        //         left++;
        //     }
        //     if(sum==k){
        //         //maxlen=Math.max(maxlen,right-left+1);
        //         count++;
        //     }
        //     right++;
        //     if(right<n) sum+=nums[right];
        // }
        // return count;
        int count = 0;
        int prefixSum = 0;
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);

        for (int num : nums) {
            prefixSum += num;
            count += map.getOrDefault(prefixSum - k, 0);
            map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
        }
        return count;
        
    }
}