class Solution {
    public boolean canJump(int[] nums) {
        if(nums.length == 0){return true;}
        int maxDt = nums[0];

        for(int i=0;i<nums.length;i++){
            if(maxDt < i){
                return false;
            }
            maxDt = Math.max(maxDt,i+nums[i]);
        }

        return true;
    }
}
