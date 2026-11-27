package org.example;

public class Stapel {
    //eigene Liste erstellt, mit der dann die Methoden aufgerufen werden
    private ListWithInternalArray list;
    public Stapel(){
        list=new ListWithInternalArray();
    }
    // legt ein Element auf den Stapel
    public void push(Object element) {
        list.add(element, list.getSize());
    }

    // liefert eine Referenz auf das oberste Element des Stapels
    public Object peek() {
        return list.getElementAt(list.getSize()-1);
    }

    // liefert eine Referenz auf das oberste Element des Stapels.
    // Gleichzeitig wird das Element vom Stapel entfernt
    public Object pop() {
        return list.removeElementAt(list.getSize()-1);
    }

    // gibt an, ob der Stapel leer ist
    public boolean isEmpty() {
        return list.getSize()==0;
    }
}
