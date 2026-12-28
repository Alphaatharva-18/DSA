class Solution {
    public boolean isPowerOfTwo(int n)
    {
     if(n==1)
    {
        return true;
    }

    if(n <= 0)
    {
    return false;
    }
    int a= n/2;

    if(n%2==0)
    {
        
        return isPowerOfTwo(a);
    }
     return false; 
    }
}