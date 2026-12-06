class Solution {

    public int getSum(int a, int b) {
        var res = 0;
        var carry = 0;
        int mask = 1;

        while (mask != 0) {
            var a_bit = (a & mask) != 0 ? 1 : 0;
            var b_bit = (b & mask) != 0 ? 1 : 0;

            var curr = a_bit ^ b_bit ^ carry;

            if (curr != 0) res |= mask;
            
            carry = (a_bit & b_bit) | ((a_bit ^ b_bit) & carry);
            mask <<= 1;
        }
        return res;
    }
}