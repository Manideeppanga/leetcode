class Solution {
    public int atmost(int[] nums,int k){
        int n = nums.length;
        int l = 0,r = 0;
        int count = 0;
        HashMap<Integer,Integer> mp = new HashMap<>();
        while(r < n){
            mp.put(nums[r],mp.getOrDefault(nums[r] , 0) + 1);
            while(mp.size() > k){
                mp.put(nums[l],mp.get(nums[l]) - 1);
                if(mp.get(nums[l]) == 0){
                    mp.remove(nums[l]);
                }
                l++;
            }
            count += r - l + 1;
            r++;
        }
        return count;
    }
    public int subarraysWithKDistinct(int[] nums, int k) {
        int count = atmost(nums,k) - atmost(nums,k - 1);
        return count;
    }
}