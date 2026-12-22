class Solution
{
    public void reverseStack(Stack<Integer> st)
    {
        if(st.isEmpty())
        {
             return ; 
        }

        int top =st.pop();
        reverseStack(st);
        pushAtButtom(st,top);
        }   

    public  void pushAtButtom(Stack <Integer> s , int data)
    {
        if(s.isEmpty())
        {
            s.push(data);
            return;
        }
            int top = s.pop();
            pushAtButtom(s,data);
            s.push(top);
    }
}