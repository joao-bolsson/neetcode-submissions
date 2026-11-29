/*

sum = 2

     t
 i
[1,0,2,1,0]


*/

class Solution {
    public boolean canJump(int[] nums) {
        var t = nums.length - 1;
        for (var i = nums.length - 2; i >= 0; i--) {
            if (nums[i] >= t - i) {
                t = i;
            }
        }
        return t == 0;
    }
}
