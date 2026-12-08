/*

1
3
0
2

2  1
3  1
1  1

[0,1,2,3]

map {

}

*/
class MinStack {

    Stack<Integer> mainStack = new Stack<Integer>();
    Stack<Integer> minStack = new Stack<Integer>();

    public MinStack() {
        
    }
    
    public void push(int val) {
        mainStack.push(val);
        var minPeek = minStack.isEmpty() ? val : minStack.peek();
        minStack.push(Math.min(val, minPeek));
    }
    
    public void pop() {
        mainStack.pop();
        minStack.pop();
    }
    
    public int top() {
        return mainStack.peek();
    }
    
    public int getMin() {
        return minStack.peek();
    }
}
