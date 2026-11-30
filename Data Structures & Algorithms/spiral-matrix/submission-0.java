class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        var moves = new int[][] {
            {0,1}, // right
            {1, 0}, // down
            {0,-1}, // left
            {-1, 0}, // up
        };

        var res = new ArrayList<Integer>();

        var VISITED = 101;

        var currDir = 0;
        int i = 0, j = 0;
        OUTER: while (matrix[i][j] != VISITED) {
            res.add(matrix[i][j]);
            matrix[i][j] = VISITED;

            var nI = i + moves[currDir][0];
            var nJ = j + moves[currDir][1];

            var round = 0;
            while (nI >= matrix.length || nI < 0 || nJ >= matrix[nI].length || nJ < 0 
            || matrix[nI][nJ] == VISITED) {
                currDir = (currDir + 1) % moves.length; 
                nI = i + moves[currDir][0];
                nJ = j + moves[currDir][1];
                if (round++ > 4) break OUTER;
            }
            i = nI;
            j = nJ;
        }
        return res;
    }
}
