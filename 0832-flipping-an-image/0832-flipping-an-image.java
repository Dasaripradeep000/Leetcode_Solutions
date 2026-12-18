class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
        int n = image.length;
        int[][] reverse = new int[n][n];
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                reverse[i][n-j-1] = image[i][j];
            }
        }
        int[][] inverse = new int[n][n];
        for(int i=0; i<n ; i++){
            for(int j=0; j<n; j++){
                if(reverse[i][j] == 1){
                    inverse[i][j] =0;
                }
                else{
                    inverse[i][j] = 1;
                }
            }
        }
        return inverse;
    }
}