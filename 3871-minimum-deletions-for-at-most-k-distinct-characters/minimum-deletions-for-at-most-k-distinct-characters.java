class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for(int i = 0;i < s.length();i++){
            freq[s.charAt(i) - 'a']++;
        }
        int ans = 0;
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int i = 0;i < 26;i++){
            if(freq[i] > 0)
            pq.add(freq[i]);
        }
        int sz = pq.size();
        while(sz > k){
            ans += pq.poll();
            sz--;
        }
        return ans;
    }
}