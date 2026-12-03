class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        int n = nums.length;
        int l = 0,r = 0;
        long sum = 0,maxSum = 0;
        Set<Integer> set = new HashSet<>();
        while(r < n){
            while(set.contains(nums[r]) || r - l >= k){
                set.remove(nums[l]);
                sum -= nums[l];
                l++;
            }
            sum += nums[r];
            set.add(nums[r]);
            r++;
            if(r - l == k)
            maxSum = Math.max(sum,maxSum);
        }
        return maxSum;
    }
}