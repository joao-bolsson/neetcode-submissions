/*

target=14

                      j
 i
[1,3,4,5,7,9,10,11,12,13,15]

*/
class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int i = 0, j = numbers.length - 1;

        while (i < j) {
            var sum = numbers[i] + numbers[j];
            if (sum > target) j--;
            else if (sum < target) i++;
            else break;
        }
        return new int[]{i+1, j+1};
    }
}
