class Solution {
    public int maxSubArray(int[] nums) {
        int prevsum = 0;
        int max = Integer.MIN_VALUE;

        for(int i=0;i<nums.length;i++){
            int currSum = prevsum + nums[i];
            if(currSum > nums[i]){
                prevsum = currSum;
            }else{
                prevsum = nums[i];
            }
            max = Math.max(max,prevsum);
        }
        return max;
        
    }
}
