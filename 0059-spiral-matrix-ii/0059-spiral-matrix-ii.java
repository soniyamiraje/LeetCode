class Solution {
    public int[][] generateMatrix(int n) {
        int[][] matrix = new int[n][n];

        int srow = 0, erow = matrix.length - 1, scol = 0, ecol = matrix[0].length - 1;
        int value = 1;
        while(srow <= erow && scol <= ecol){

            //top
            for(int j = scol; j <= ecol; j++){
                matrix[srow][j] = value;
                value++;
            }

            //right
            for(int i = srow + 1; i <= erow; i++){
                matrix[i][ecol] = value;
                value++;
            }

            //bottom
            for(int j = ecol - 1; j >= scol; j--){
                if(srow == erow)
                    break;
                matrix[erow][j] = value;
                value++;
            }


            //left
            for(int i = erow - 1; i >= srow + 1; i--){
                if(scol == ecol)
                    break;
                matrix[i][scol] = value;
                value++;
            }
            srow++;
            erow--;
            scol++;
            ecol--;
        } 

        return matrix;
    }
}