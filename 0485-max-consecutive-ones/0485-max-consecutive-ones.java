class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int i = 0;
        int count = 0;
        int maxCount = 0;

        while(i<nums.length){
            if(nums[i] == 1){
                count++;
                if(count>maxCount){
                    maxCount = count;
                }
                i++;
                
            }
            else if(nums[i] == 0){
                count = 0;
                i++;
            }
        }
        return maxCount;
    }
}