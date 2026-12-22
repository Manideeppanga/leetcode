class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b) -> Integer.compare(a[0],b[0]));
        List<List<Integer>> temp = new ArrayList<>();
        int r = intervals.length;
        for(int i = 0;i < r;i++){
            int start = intervals[i][0];
            int end = intervals[i][1];
            if(temp.isEmpty() || intervals[i][0] > temp.get(temp.size() - 1).get(1)){
                List<Integer> t = new ArrayList<>();
                t.add(intervals[i][0]);
                t.add(intervals[i][1]);
                temp.add(t);
            }
            else {
            // if(!temp.isEmpty() && intervals[i][0] <= temp.get(temp.size() - 1).get(1)){
                end = Math.max(intervals[i][1] , temp.get(temp.size() - 1).get(1));
                temp.get(temp.size() - 1).set(1,end);
            // }
            }
            
        }
        int n = temp.size();
        int[][] ans = new int[n][2];
        for(int i = 0;i < n;i++){
            ans[i][0] = temp.get(i).get(0);
            ans[i][1] = temp.get(i).get(1);
        }
        return ans;
    }
}