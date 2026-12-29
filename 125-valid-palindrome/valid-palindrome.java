class Solution {
    public boolean isPalindrome(String s) 
    {
        s = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        return check(s, 0, s.length() - 1);
    }
     public boolean check(String s, int i, int j)
    {
        if(i>=j)
        {
            return true; 
        }
        
        if(s.charAt(i)==s.charAt(j))
        {
            i++;
            j--;
            return check(s,i,j);
        }
        else 
        {
            return false ; 
        }
      //  return true ; 
    }
}