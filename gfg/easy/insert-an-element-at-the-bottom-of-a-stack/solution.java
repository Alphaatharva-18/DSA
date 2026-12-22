class Solution {
    public Stack<Integer> insertAtBottom(Stack<Integer> s, int x) {

        if(s.isEmpty()) {
            s.push(x);
            return s;
        }

        int top = s.pop();
        insertAtBottom(s, x);
        s.push(top);

        return s;
    }
}