class MyLinkedList {

    public static class Node
    {
        int data;
        Node next;

        public Node(int data)
        {
            this.data = data;
            this.next = null;
        }
    }
    Node head;
    Node tail;

    public MyLinkedList()
    {
        head = null;
        tail = null;
    }

    public int get(int index)
    {
        Node temp = head ; 
        int idx = 0;

        while(temp!=null)
        {
            
            if(idx == index)
            {
                return temp.data ; 
            }
            idx++ ; 
            temp = temp.next;
        }   
     return -1 ;    
    }
    
    public void addAtHead(int val) 
    {
        Node newNode = new Node (val);
            
            if(head== null)
            {
                head = tail = newNode ;
                return ; 
            }
            else 
            {
                newNode.next = head ; 
                head = newNode ; 
            }
        
    }
    
    public void addAtTail(int val) 
    {
       Node newNode = new Node (val);
            
            if(head== null)
            {
                head = tail = newNode ;
                return ; 
            }
            tail.next = newNode ; 
            tail = newNode ;  
    }
    
    public void addAtIndex(int index, int val) 
    {
        Node newNode = new Node (val);

            Node temp = head ; 
            int idx = 0;
            
             if(index == 0)
                {
                    addAtHead(val);
                    return;
                }
            
            while (temp != null)
            {
                idx++;
                if(idx == index)
                {
                    newNode.next = temp.next ; 
                    temp.next = newNode; 
                    if(newNode.next == null)
                    {
                        tail = newNode ; 
                    }   
                    break;
                }
                temp = temp.next ; 
            }
        }
    public void deleteAtIndex(int index)
    {
     if(head == null || index < 0)
    {
        return;
    }

    if(index == 0)
{
    head = head.next;

    if(head == null)
    {
        tail = null;
    }

    return;
}

    Node temp = head;
    int idx = 0;

    while(temp.next != null)
    {
        idx++;

        if(idx == index)
        {
            temp.next = temp.next.next;

            if(temp.next == null)
            {
                tail = temp;
            }

            return;
        }

        temp = temp.next;
    }
    }
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */