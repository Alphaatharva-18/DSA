class Solution {
    public int largest(int[] nums)
    {
        return findMax(nums, 0);
    }

    public int findMax(int[] nums, int i)
    {
        // Base case
        if(i == nums.length - 1)
        {
            return nums[i];
        }

        // Recursive call
        int max = findMax(nums, i + 1);

        // Compare elements
        if(nums[i] > max)
        {
            max = nums[i];
        }

        return max;
    }
}