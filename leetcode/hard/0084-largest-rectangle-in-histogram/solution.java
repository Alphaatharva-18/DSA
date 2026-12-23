class Solution {
    public int largestRectangleArea(int[] heights) {
        
        Stack <Integer> s = new Stack<> ();
        int nextSmallerLeft [] = new int [heights.length];
        int nextSmallerRight [] = new int [heights.length];

        // next left smaller 
        for(int i =0 ; i< heights.length ; i++)
        {
            int currentElement =heights[i]; 

            while (!s.isEmpty() && currentElement <= heights[s.peek()])
            {
                s.pop();
            }
            if(s.isEmpty())
            {
                nextSmallerLeft[i]= -1;
            }
            else 
            {
                nextSmallerLeft[i] = s.peek() ; 
            }
            s.push(i);
        }
        s.clear();
        // next smaller right
        for(int i=heights.length-1 ; i>=0 ; i--)
        {
            int currentElement = heights[i]; 

            while (!s.isEmpty() && currentElement <= heights[s.peek()])
            {
                s.pop();
            }
            if(s.isEmpty())
            {
                nextSmallerRight[i]= heights.length;
            }
            else 
            {
                nextSmallerRight[i] = s.peek() ; 
            }
            s.push(i);
        }
        
        //int area [] = new int [heights.length];

        int max =0 ;
        for (int i=0 ; i<heights.length ; i++)
        {
            int width = nextSmallerRight[i] - nextSmallerLeft[i] - 1 ;
            int area = heights[i] * width;
            max = Math.max(area, max);
        }

        return max;
    }
}