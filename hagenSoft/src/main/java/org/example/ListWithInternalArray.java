package org.example;

public class ListWithInternalArray {
    private Object[] elements;
    public ListWithInternalArray(){
        elements=new Object[0];
    }
    // Fügt das übergebene Element an der angegebenen Position ein.
    // Die nachfolgenden Elemente verschieben sich nach hinten.
    public void add(Object elem, int index){
        Object[] newElements = new Object[elements.length+1];
        for(int i=0; i<index;i++){
            newElements[i]=elements[i];
        }
        newElements[index]=elem;
        for(int i=index; i<elements.length; i++){
            newElements[i+1]=elements[i];
        }

        elements=newElements;
    }

    // Liefert eine Referenz auf das Element an der angegebenen Position.
    public Object getElementAt(int index){
        return elements[index];
    }

    // Liefert eine Referenz auf das Element an der angegebenen Position und entfernt es
    // gleichzeitig aus der Liste. Nachfolgende Elemente werden ggf. nach vorne verschoben.
    public Object removeElementAt(int index){
        Object element=elements[index];
        Object[] newElements = new Object[elements.length-1];
        for(int i=0; i<index; i++){
            newElements[i]=elements[i];
        }
        for(int i=index+1; i<elements.length-1;  i++){
            newElements[i-1]=elements[i];
        }
        elements=newElements;
        return element;
    }

    // Liefert die Anzahl der Elemente in der Liste
    public int getSize(){
        return elements.length;
    }
}
