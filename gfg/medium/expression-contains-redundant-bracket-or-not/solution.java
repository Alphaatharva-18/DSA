class Solution {
    public boolean checkRedundancy(String s) {
        
        Stack <Character> c = new Stack<>();
        
        for(int i=0 ; i<s.length();i++)
        {
            char ch = s.charAt(i);
            
            if(ch == ')')
            {
                int count =0 ;
                
                while(!c.isEmpty() && c.peek() != '(')
                {
                    c.pop();
                    count++ ; 
                }
                if(count < 2)
                {
                   return true ; 
                }
                else 
                {
                   c.pop() ; 
                }
            }
            else 
            {
                c.push(ch);
            }
        }
        return false ; 
    }
}
