/*
                             i
temperatures = [89,62,70,58,47,47,46,76,100,70]


47  - 5
76  - 7
100 - 8

res = [2, 1, 1, 0, 0]
*/

class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        var res = new int[temperatures.length];

        var stack = new Stack<Integer>();

        for (var i = res.length - 1; i >= 0; i--) {
            while (!stack.isEmpty() && temperatures[stack.peek()] <= temperatures[i]) {
                stack.pop();
            }

            if (!stack.isEmpty()) res[i] = stack.peek() - i;
            
            stack.push(i);
        }

        return res;
    }
}
