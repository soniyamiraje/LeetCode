class Solution {
    public List<Integer> luckyNumbers(int[][] matrix) {
        List<Integer> list = new ArrayList<>();

        for (int i = 0; i < matrix.length; i++) {
            boolean isLucky = true;

            int col = -1;
            int min = Integer.MAX_VALUE;
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] < min) {
                    min = matrix[i][j];
                    col = j;
                }
            }

            for (int row = 0; row < matrix.length; row++) {
                if (matrix[row][col] > min) {
                    isLucky = false;
                    break;
                }
            }
            if (isLucky) {
                list.add(min);

            }

        }
        return list;

    }
}