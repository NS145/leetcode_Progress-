class Solution {
    public int maxSubArray(int[] nums) {
        int currSubArr = 0;
        int maxSubArr = Integer.MIN_VALUE;
        for(int i=0; i<nums.length; i++){
            currSubArr += nums[i];
            maxSubArr = Math.max(maxSubArr, currSubArr);
            if(currSubArr< 0) currSubArr = 0;
        }
        return maxSubArr;
    }
}