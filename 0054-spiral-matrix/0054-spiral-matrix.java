class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {

        List<Integer> list = new ArrayList<>();
        int m = matrix.length, n = matrix[0].length;
        int srow = 0, erow = m - 1, scol = 0, ecol = n - 1;     

        while(srow <= erow && scol <= ecol){
            //top
            for(int j = scol; j <= ecol; j++){
                list.add(matrix[srow][j]);
            }

            //right
            for(int i = srow + 1; i <= erow; i++){
                list.add(matrix[i][ecol]);
            }

            //bottom
            for(int j = ecol-1; j >= scol; j--){
                if(srow == erow)
                    break;
                list.add(matrix[erow][j]);
            }

            //left
            for(int i = erow-1; i > srow; i--){
                if(scol == ecol)
                    break;
                list.add(matrix[i][scol]);
            }

            srow++;erow--;scol++;ecol--;
        }

        return list;
    }
}