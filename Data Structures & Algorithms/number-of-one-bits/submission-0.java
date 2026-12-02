class Solution {
    public int hammingWeight(int n) {
        var count = 0;
        while (n > 0) {
            if ((n & 1) == 1) count++;
            n = n >> 1;
        }

        return count;
    }
}
