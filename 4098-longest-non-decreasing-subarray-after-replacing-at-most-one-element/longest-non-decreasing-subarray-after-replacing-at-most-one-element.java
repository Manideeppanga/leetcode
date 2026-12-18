class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if(n <= 1) return n;
        int[] prefix = new int[n];
        int[] suffix = new int[n];
        Arrays.fill(prefix,1);
        for(int i = 1;i < n;i++){
            if(nums[i] >= nums[i - 1]){
                prefix[i] = prefix[i - 1] + 1;
            }
            else{
                prefix[i] = 1;
            }
        }
        Arrays.fill(suffix,1);
        for(int i = n - 2;i >= 0;i--){
            if(nums[i] <= nums[i + 1]){
                suffix[i] = suffix[i + 1] + 1;
            }
            else{
                suffix[i] = 1;
            }
        }
        int maxp = 0,maxs = 0;
        for(int i = 0;i < n;i++){
            maxp = Math.max(prefix[i],maxp);
            maxs = Math.max(suffix[i],maxs);
        }
        int ans = Math.max(maxp,maxs);
        ans = Math.max(ans,suffix[1] + 1);
        ans = Math.max(ans,prefix[n - 2] + 1);
        for(int i = 1;i < n - 1;i++){
            ans = Math.max(ans,prefix[i - 1] + 1);
            ans = Math.max(ans,suffix[i + 1] + 1);
            if(nums[i - 1] <= nums[i + 1]){
                ans = Math.max(ans,prefix[i - 1] + suffix[i + 1] + 1);
            }
        }
        return ans;
    }
}