class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {

        HashMap<Integer,Integer> maps = new HashMap<> ();

        Stack <Integer> s = new Stack <>();

        for (int i = nums2.length-1 ; i>=0;i--)
        {
           // int currentElement = nums2[i];
            while(!s.isEmpty() && nums2[i]>=nums2[s.peek()])
            {
                s.pop();
            }
            if(s.isEmpty())
            {
                maps.put(nums2[i],-1);
            }
            else 
            {
                maps.put(nums2[i],nums2[s.peek()]);
            }
            s.push(i);
        }  

        int nextGreater[] = new int[nums1.length];

        for(int i=0 ; i<nums1.length;i++)
        {
            nextGreater[i] = maps.get(nums1[i]);   
        }
        return nextGreater ;
    }
}