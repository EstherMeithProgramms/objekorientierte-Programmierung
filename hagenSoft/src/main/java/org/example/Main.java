package org.example;


public class Main {
    public static void main(String[] args) {
       ListWithInternalArray liste =new ListWithInternalArray();
       liste.add(1,0);
       liste.add(3,1);
       liste.add(2,2);
       liste.add(4,3);
       liste.add(5,4);

       System.out.println(liste.getSize());
       System.out.println(liste.getElementAt(2));
       liste.removeElementAt(2);
       System.out.println(liste.getSize());
       System.out.println(liste.getElementAt(2));

       Stapel stapel = new Stapel();

       stapel.push("A");
       stapel.push("B");
       stapel.push("C");

       System.out.println("---");
       System.out.println(stapel.peek());
       System.out.println(stapel.pop());
       System.out.println(stapel.peek());
       System.out.println(stapel.isEmpty());
    }
}
