class Solution {
    public int countDigits(int num)
    {
        return check(num, num);
    }

    public int check(int num, int n)
    {
        if(n == 0)
        {
            return 0;
        }

        int a = n % 10;
        int count = 0;

        // Check whether a divides num
        if(num % a == 0)
        {
            count ++; 
        }

        // Reduce n
        n = n/10 ; 

        // Return count + recursive call
       return count +  check (num , n );
    }
}