class Solution {
    public String kthDistinct(String[] arr, int k) {
        String ans = "";
        int n = arr.length;
        LinkedHashMap<String,Integer> mp = new LinkedHashMap<>();
        for(int i = 0;i < n;i++){
            mp.put(arr[i],mp.getOrDefault(arr[i] , 0) + 1);
        }
        for(Map.Entry<String,Integer> entry : mp.entrySet()){
            if(entry.getValue() == 1){
                ans = entry.getKey();
                k--;
            }
            if(k == 0){
                break;
            }
        }
        if(k > 0){
            return "";
        }
        return ans;
    }
}