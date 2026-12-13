class Solution {
    public int[][] matrixBlockSum(int[][] mat, int k) {
        int r = mat.length;
        int c = mat[0].length;
        int[][] ans = new int[r][c];
        for(int i = 0;i < r;i++){
            for(int j = 0;j < c;j++){
                int sum = 0;
                for(int l = i - k;l <= i + k;l++){
                    for(int m = j - k;m <= j + k;m++){
                        if(l >= 0 && l < r && m >= 0 && m < c){
                            sum += mat[l][m];
                        }
                    }
                }
                ans[i][j] = sum;
            }
        }
        return ans;
    }
}