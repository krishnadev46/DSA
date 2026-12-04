
class Solution {
    static void fun(int m, int n, int[][] dp) {

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {

                if(i == 0 && j == 0) {
                    dp[i][j] = 1;
                }
                else {
                    int right = 0;
                    int down = 0;

                    if(j > 0) {
                        right = dp[i][j-1];
                    }

                    if(i > 0) {
                        down = dp[i-1][j];
                    }

                    dp[i][j] = right + down;
                }
            }
        }
    }

    public int uniquePaths(int m, int n) {

        int[][] dp = new int[m][n];

        fun(m, n, dp);

        return dp[m-1][n-1];
    }
}
