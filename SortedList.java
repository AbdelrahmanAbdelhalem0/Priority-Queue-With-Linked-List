
package com.mycompany.dsa_queue;

public class SortedList {
    private Link first;
    public SortedList(){first=null;}
    public boolean isEmpty(){return (first == null);}
    public void insert(long key){
        Link newLink = new Link(key);
        Link previous = null;
        Link current = first;
        
        while(key > current.data && current != null){
            previous = current;
            current = current.next;
        }
        if(previous == null){first= newLink;}else{
            previous.next = newLink;
        }
        newLink.next = current;
    }
    
    public long remove(){
        Link temp = first;
        first = first.next;
        return temp.data;
    }
    
    public long peek(){return first.data;}
}
