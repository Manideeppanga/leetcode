class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> list = new ArrayList<>();
        int i = 0,j = 0;
        int sr = 0,er = matrix.length - 1,sc = 0,ec = matrix[0].length - 1;
        while(sr <= er && sc <= ec){
                for(j = sc;j <= ec;j++){
                    list.add(matrix[sr][j]);
                }
                for(i = sr + 1;i <= er;i++){
                    list.add(matrix[i][ec]);
                }
                for(j = ec - 1;j >= sc;j--){
                    if(sr == er){
                        break;
                    }
                    list.add(matrix[er][j]);
                }
                for(i = er - 1;i > sr;i--){
                    if(sc == ec){
                        break;
                    }
                    list.add(matrix[i][sc]);
                }
            sr++;
            sc++;
            er--;
            ec--;
        }
        return list;
    }
}