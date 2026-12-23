class Solution {
    public ArrayList<Integer> nextLargerElement(int[] arr) {
            
            int nextGreater[] = new int [arr.length] ; 
            Stack <Integer> s = new Stack<>();
            
            for(int i=arr.length-1; i>=0 ; i--)
            {
                int currentElement = arr[i];
                
                while(!s.isEmpty() && currentElement >= arr[s.peek()])
                {
                    s.pop();
                }
                
                if(s.isEmpty())
                {
                    nextGreater[i] = -1 ; 
                }
                
                else 
                {
                    nextGreater[i] = arr[s.peek()];
                }
                s.push(i);
            }
            
            
            ArrayList<Integer> list = new ArrayList<>();
            for(int i=0 ; i<arr.length ; i++)
            {
                list.add(nextGreater[i]);
            }
            return list;
    }
}