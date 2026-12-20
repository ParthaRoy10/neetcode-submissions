class Solution {
    public int maxSubArray(int[] nums) {
        int[] ps = new int[nums.length+1];
        int max = Integer.MIN_VALUE;

        for(int i=1;i<ps.length;i++){
            ps[i] = Math.max(nums[i-1]+ps[i-1],nums[i-1]);
            max = Math.max(max,ps[i]);
        }
        return max;
        
    }
}
