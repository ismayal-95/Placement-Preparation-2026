https://leetcode.com/problems/concatenation-of-array/description/

class ConcatenationOfArray {
    public int[] getConcatenation(int[] nums) {
        int n=nums.length;
        int arr[]=new int[2*n];
        for(int i=0;i<n;i++){
            arr[i+n]=arr[i]=nums[i];
        }
        return arr;

    }
}