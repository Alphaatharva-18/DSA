class Solution {
    public ArrayList<Integer> calculateSpan(int[] arr) {
        
        Stack <Integer> s = new Stack<>();
        int span[] = new int[ arr.length];
        
        span[0]=1;
        s.push(0);
        
        for(int i=1 ; i< arr.length; i++)
        {
            int currentPrice = arr[i]; 

            while(!s.isEmpty() && currentPrice >= arr[s.peek()])
            {
                s.pop();
            }
            
            if(s.isEmpty())
            {
                span[i]=i+1;
            }
            else 
            {
                int prevePrice = s.peek();
                span[i]= i - prevePrice;
                
            }
            s.push(i);
        }
        ArrayList<Integer> list = new ArrayList<>();

        for (int value : span) {
            list.add(value);
        }
        return list;
        
    }
}