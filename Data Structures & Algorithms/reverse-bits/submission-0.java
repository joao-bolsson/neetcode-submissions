class Solution {
    public int reverseBits(int n) {
        // 00000000000000000000000000000011
        // 00000000000000000000000000000001

        // 00000000000000000000000000000001

        var count = 32;
        var reversed = 0;
        while (--count >= 0) {
            var bit = n & 1;
            bit = bit << count;

            n = n >> 1;

            reversed += bit;
        }
        return reversed;
    }
}
