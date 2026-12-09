/*

3
3 *   

*/
class Solution {

    boolean isOperator(String token) {
        return token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/");
    }

    int doOperation(int a, int b, String token) {
        if (token.equals("+")) return a + b;
        if (token.equals("-")) return a - b;
        if (token.equals("*")) return a * b;
        return a / b;
    }

    public int evalRPN(String[] tokens) {
        var stack = new Stack<Integer>();
        var op = "";

        for (var token : tokens) {
            if (isOperator(token)) {
                var b = stack.pop();
                var a = stack.pop();

                stack.push(doOperation(a, b, token));
            } else {
                stack.push(Integer.parseInt(token));
            }
        }
        return stack.pop();
    }
}
