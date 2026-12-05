/*

4

[0,1,2,4]

0+1+2+3+4 = 10

0+1+2+4=7

*/
class Solution {
    public int missingNumber(int[] nums) {
        var res = 0;
        for (var i = 1; i <= nums.length; i++) res ^= i;
        for (var n : nums) res ^= n;
        return res;
    }
}
