class Solution {
    public void merge(int[] nums,int low,int mid,int high){
        List<Integer> list = new ArrayList<>();
        int i = low,j = mid + 1;
        while(i <= mid && j <= high){
            if(nums[i] < nums[j]){
                list.add(nums[i]);
                i++;
            }
            else{
                list.add(nums[j]);
                j++;
            }
        }
        while(i <= mid){
            list.add(nums[i]);
            i++;
        }
        while(j <= high){
            list.add(nums[j]);
            j++;
        }
        for(int k = 0;k < list.size();k++){
            nums[low + k] = list.get(k);
        }
    }
    public long mergesort(int[] nums,int l,int h,long count){
        if(l >= h) return count;
        int mid = (l + h) / 2;
        count = mergesort(nums,l,mid,count);
        count = mergesort(nums,mid + 1,h,count);
        count += countPairs(nums,l,mid,h);
        merge(nums,l,mid,h);
        return count;
    }
    public long countPairs(int[] nums,int l,int mid,int h){
        long count = 0;
        int j = mid + 1;
        for(int i = l;i <= mid;i++){
            while(j <= h && nums[i] > 2L * nums[j]){
                j++;
            }
            count += j - (mid + 1);
        }
        return count;
    }
    public int reversePairs(int[] nums) {
      long count = mergesort(nums, 0 ,nums.length - 1, 0);
       return (int)count;
    }
}