class Solution {
    public boolean isValid(String s) {

        Stack <Character> c = new Stack <>();

        for(int i=0 ;i<s.length() ; i++)
        {
            if((s.charAt(i))== '{'|| (s.charAt(i))== '(' || (s.charAt(i))=='[')
            {
                c.push(s.charAt(i));
            }
            else 
            {
                if(c.isEmpty())
                {
                    return false ;  
                }
            
            if(s.charAt(i)==')'  && c.peek()=='('|| 
                s.charAt(i)=='}'&& c.peek()=='{' ||
               s.charAt(i)==']'&& c.peek()== '[')
            {
                c.pop();
            }
            else 
            {
                return false ; 
            }
        }
        }
        if(c.isEmpty())
        {
            return true;
        }
        else 
        {
            return false;
        }

    }
}