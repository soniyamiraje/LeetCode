class Solution {
    public int diagonalSum(int[][] matrix) {
        int sum = 0;
        for(int i = 0; i < matrix.length; i++){
            for(int j = 0; j < matrix.length; j++){
                if(i == j)
                    sum += matrix[i][j];

                if(i + j == matrix.length - 1 && i != j)
                    sum += matrix[i][j];
            }
        }

        return sum;
    }
}