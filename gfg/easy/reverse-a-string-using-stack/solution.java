class Solution {
    public String reverse(String s) {
        
        Stack <Character> st = new Stack <>();
        
        int idx = 0;
        
        while(idx<s.length())
        {
            st.push(s.charAt(idx));
            idx++;
        }
        
        StringBuilder sb = new StringBuilder("");
        
        while(!st.isEmpty())
        {
            char top= st.pop();
            sb.append(top);
        }
        return sb.toString();
    }
}