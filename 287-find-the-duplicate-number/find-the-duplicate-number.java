class Solution {
    public int findDuplicate(int[] nums) {
        Set<Integer> set = new HashSet<>();
        int ans = -1;
        for(int i : nums){
            if(set.contains(i)){
                ans = i;
                break;
            }
            set.add(i);
        }
        return ans;
    }
}