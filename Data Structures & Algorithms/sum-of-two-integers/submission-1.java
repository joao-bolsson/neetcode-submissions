class Solution {
    public int getSum(int a, int b) {
        var res = 0;
        var carry = 0;
        for (var i = 0; i < 32; i++) {
            var a_bit = (a >> i) & 1;
            var b_bit = (b >> i) & 1;

            var curr = a_bit ^ b_bit ^ carry;

            if (curr != 0) res |= (1 << i);
            
            carry = (a_bit & b_bit) | ((a_bit ^ b_bit) & carry);
        }

        return res;
    }
}