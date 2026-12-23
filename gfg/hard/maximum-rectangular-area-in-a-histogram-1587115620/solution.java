class Solution {
    public static int getMaxArea(int arr[]) {
        
        Stack <Integer> s = new Stack<>();
        int nextSmallerLeft []= new int[arr.length];
        int nextSmallerRight [] = new int [arr.length];
        
        // next Smaller Left 
         for(int i=0 ; i<arr.length ;  i++)
        {
            int currentElement = arr[i];
            
            while(!s.isEmpty() && currentElement <= arr[s.peek()])
            {
                s.pop();
            }
            
            if(s.isEmpty())
            {
                nextSmallerLeft[i]= -1 ; 
            }
            else 
            {
                nextSmallerLeft[i]= s.peek();
            }
            s.push(i);
        }
        
        s.clear();
        //  next Smaller Right 
         
       
        for(int i=arr.length -1 ; i>=0 ;  i--)
        {
            int currentElement = arr[i];
            
            while(!s.isEmpty() && currentElement <= arr[s.peek()])
            {
                s.pop();
            }
            
            if(s.isEmpty())
            {
                nextSmallerRight[i]= arr.length ; 
            }
            else 
            {
                nextSmallerRight[i]= s.peek();
            }
            s.push(i);
        }
        int max=0;
        for(int i =0 ; i < arr.length ; i++)
        {
             
            int area = arr[i] * ( nextSmallerRight[i]- nextSmallerLeft[i] - 1); 
            max = Math.max(area,max);
        }
        return max; 
    }
}
