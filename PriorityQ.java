
package com.mycompany.dsa_queue;

public class PriorityQ {
    private SortedList sortList;
    
    public PriorityQ(){sortList = new SortedList();}
    public void insert(long value){sortList.insert(value);}
    public long remove(){return sortList.remove();}
    public long peekMin(){return sortList.peek();}
    public boolean isEmpty(){return sortList.isEmpty();}
    
}
