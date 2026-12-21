class Solution {
    public long extremumRatioSum(int[] nums) {
        long sum = nums.length;
        int k = 1;
        for(int i = 1;i < nums.length;i++){
            if(nums[i] == nums[i - 1]){
                sum += k;
                k++;
            }
            else{
                k = 1;
            }
        }
        return sum;
    }
}