class Solution {
    public boolean isPowerOfThree(int n)
    {
        return check(n, 1);
    }

    public boolean check(int n, long i)
    {
        if(i == n)
        {
            return true;
        }

        if(i > n)
        {
            return false;
        }

        return check(n, i * 3);
    }
}