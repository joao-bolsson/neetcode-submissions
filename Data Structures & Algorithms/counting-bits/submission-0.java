class Solution {

    int countOnes(int n) {
        var count = 0;
        while (n > 0) {
            if ((n & 1) == 1) count++;
            n = n >> 1;
        }
        return count;
    }

    public int[] countBits(int n) {
        var res = new int[n+1];
        for (var i = 0; i <= n; i++) res[i] = countOnes(i);
        return res;
    }
}
