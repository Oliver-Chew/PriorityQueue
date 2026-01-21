/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package PriorityQueue;

public class Element {
    private String value;
    private Element previous;
    private Element next;
    private int priority;
        
    public Element(String value, Element previous, Element next, int priority)
    {
        this.value = value;
        this.previous = previous;
        this.next = next;
        this.priority=priority;
    }      
    
    @Override
    public String toString()
    {       
        return value;
    }

    public String Value()
    {
        return value;              
    }
   
    public Element Previous()
    {
        return previous;                
    }
    
    public void Previous(Element value)
    {
        previous = value;                
    }
    
    public Element Next()
    {
        return next;            
    }    
    
    public void Next(Element value)
    {
        next = value;                
    }

    public int Priority()
    {
        return priority;
    }
}

