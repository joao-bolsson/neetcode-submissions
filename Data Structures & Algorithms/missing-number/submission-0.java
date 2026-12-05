/*

4

[0,1,2,4]

0+1+2+3+4 = 10

0+1+2+4=7

*/
class Solution {
    public int missingNumber(int[] nums) {
        var expectedSum = 0;
        for (var i = 1; i <= nums.length; i++) expectedSum += i;

        var sum = 0;
        for (var n : nums) sum += n;

        return expectedSum - sum;
    }
}
