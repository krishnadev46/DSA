
class Solution {
    static int fun(int m, int n) {
        int[] prev =new int[n];
        for(int i = 0; i < m; i++) {
            int[] temp=new int[n];
            for(int j = 0; j < n; j++) {
                if(i == 0 && j == 0) {
                    temp[j] = 1;
                }
                else {
                    int right = 0;
                    int down = 0;

                    if(j > 0) {
                        right = temp[j-1];
                    }

                    if(i > 0) {
                        down = prev[j];
                    }

                    temp[j] = right + down;
                }
            }
            prev=temp;
        }
        return prev[n-1];
    }

    public int uniquePaths(int m, int n) {

        return fun(m, n);

    
    }
}
