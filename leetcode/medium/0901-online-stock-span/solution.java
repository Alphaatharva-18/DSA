class StockSpanner {

    Stack <Integer> s ;
    ArrayList <Integer> list;
    int i ;
    public StockSpanner() {
    s=new Stack<>();
    list = new ArrayList<>();
    i=0;  
    }
    
    public int next(int price) {
        list.add(price);
        int span ; 

        while(!s.isEmpty()&& price >= list.get(s.peek()))
        {
            s.pop();
        }

        if(s.isEmpty())
        {
            span=i+1;
        }
        else 
        {
            span = i-s.peek();
        }
        s.push(i);
        i++;
        return (span);
    }
    
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */