class Solution {
    public void setZeroes(int[][] matrix) {
        var lines = new HashSet<Integer>();
        var columns = new HashSet<Integer>();
        for (var i = 0; i < matrix.length; i++) {
            for (var j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] == 0) {
                    lines.add(i);
                    columns.add(j);
                }
            }
        }

        for (var i = 0; i < matrix.length; i++) {
            for (var j = 0; j < matrix[i].length; j++) {
                if (lines.contains(i) || columns.contains(j)) matrix[i][j] = 0;
            }
        }
    }
}
