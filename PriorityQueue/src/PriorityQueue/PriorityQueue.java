/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package PriorityQueue;

import java.util.ArrayList;

public class PriorityQueue
{
    private Element front; //The front of the priority queue, e.g. the 1st element
    private int length = 0;

    public static void main(String[] args)
    { 
    }      
    
    public String[] asArray()
    {//Converts the priority queue into an Array List
        ArrayList<String> a = new ArrayList<String>();        
        Element e = front;
        
        while (e != null)
        {//Iterate through elements adding to the array
            a.add(e.Value());
            e = e.Next();
        }
        
        return a.toArray(new String[a.size()]);
    }
    
    public boolean isEmpty()
    {//Return if the queue is empty
        return front==null;
    }
    
    public String remove(String value)
    {//Remove the first element that has a matching value, and reorganise the queue
        Element current = front;
        boolean isFound = false;
        int i =0;

        while(i<length-1)
        {
            if((current.Value()).equals(value))
            {
                isFound=true;
                break;
            }
            current=current.Next();
            i++;
        }

        if(!isFound)
        {
            throw new IllegalArgumentException();
        }
        else if(i==0)
        {
            current.Next().Previous(null);
        }
        else if(i==length-1)
        {
            current.Previous().Next(null);
        }
        else
        {
            current.Previous().Next(current.Next()); //change previous element's NEXT pointer to the removed's NEXT.
            current.Next().Previous(current.Previous()); //change next element's PREVIOUS pointer to the removed's PREVIOUS.
        }

        length--;
        return value;
    }
   
    public String pop()
    {//Remove the last element from the queue and reorganise the queue
        if(isEmpty()) //Throw an error if the queue is empty
        {
            throw new UnsupportedOperationException();
        }
        Element current = front;// Start at the front of the LinkedList

        current.Next().Previous(null);
        front = current.Next();
        current.Next(null);
        current.Previous(null);

        length--;
        return current.Value();
    }

    public void add(String value, int priority)
    {//Insert the item into the correct position in the linked list
        Element current = front;

        if(current==null)
        {
            front = new Element(value,null,null,priority);
        }
        else
        {
            while(current.Next()!=null && current.Next().Priority()<=priority)
            {
                current=current.Next();
            }

            if(current.Next()==null)
            {
                Element element = new Element(value,current,null,priority);
                current.Next(element);
            }
            else
            {
                Element newElement = new Element(value,current,current.Next(),priority);
                current.Next(newElement);
                newElement.Next().Previous(newElement);
            }
        }
        length++;
    }

    public String peek()
    {
        return front.Value();
    }
}
