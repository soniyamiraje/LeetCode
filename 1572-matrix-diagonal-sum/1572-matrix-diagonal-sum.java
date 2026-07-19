class Solution {
    public int diagonalSum(int[][] matrix) {
        int sum = 0;
        for (int i = 0; i < matrix.length; i++) {

            //primary diagonal
            sum += matrix[i][i];

            //seconadary diagonal
            if (i != matrix.length - 1 - i) //i+j = n-1 therefore j = n-1-i
                sum += matrix[i][matrix.length - 1 - i];

        }
        return sum;
    }
}