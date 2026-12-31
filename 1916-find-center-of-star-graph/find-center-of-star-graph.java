class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length;
        int e1 = edges[0][0];
        int e2 = edges[0][1];
        boolean f1 = false;
        boolean f2 = false;
        for(int i = 1;i < n;i++){
            if(edges[i][0] == e1 || edges[i][1] == e1){
                f1 = true;
            }
            else if(edges[i][0] == e2 || edges[i][1] == e2){
                f2 = true;
            }
        }
        if(f1){
            return e1;
        }
        return e2;
    }
}