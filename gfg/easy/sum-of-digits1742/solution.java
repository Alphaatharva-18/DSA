class Solution {
    public int sumOfDigits(int n) {
        
        int mod = 0 ;
        if (n==0)
        {
            return 0;
        }
        
        int a = n % 10 ; 
        mod = mod + a; 
         n = n / 10 ; 
         
        return mod + sumOfDigits(n);
    }
}