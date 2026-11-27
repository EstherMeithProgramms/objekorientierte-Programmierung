package org.example;

import java.util.NoSuchElementException;

public class Stack {
    private Entry top;

    public boolean isEmpty(){
        return top==null;
    }
    //push mit Parameter mit auf den Stack zu legende Zeichenkette
    public void push(String s){
        top=new Entry(s,top);
}
    //peek und pop sollen eine Exception vom Typ java.util.NoSuchElementException auslösen,
    //wenn sie auf einem leeren Stapel aufgerufen werden.

    public String peek(){
        if(isEmpty()){
            throw new NoSuchElementException();
        }
        return top.element;
    }

    public String pop(){
        if(isEmpty()){
            throw new NoSuchElementException();
        }
        Entry last=top;
        top=last.next;
        return last.element;
    }
    //Methode toString, die eine Zeichenkette zurückliefert, welche den Stapel und die auf ihm
    // liegenden Elemente in sinnvoller Weise repräsentiert
@Override
    public String toString(){
        String result="Stack: [";
        Entry actual=top;
        while(actual != null){
            result += actual.element;

            if(actual.next !=null){
                result+=", ";
            }
            actual=actual.next;
        }
        result += "]";
        return result;
    }

    private static class Entry{
        String element;
        Entry next;

        Entry(String element, Entry next){
            this.element=element;
            this.next=next;
        }
    }
}
