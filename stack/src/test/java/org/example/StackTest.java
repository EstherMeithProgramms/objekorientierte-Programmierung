package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class StackTest {
    @Test
    void pushAndPop() {
        Stack stack = new Stack();

        stack.push("A");
        stack.push("B");

        assertEquals("B", stack.pop());
        assertEquals("A", stack.pop());
        assertTrue(stack.isEmpty());
    }
    @Test
    void empty(){
        Stack stack = new Stack();
        assertTrue(stack.isEmpty());
    }
    @Test
    void notEmpty(){
        Stack stack = new Stack();
        stack.push("ABC");
        assertFalse(stack.isEmpty());
    }
    @Test
    void rightToString(){
        Stack stack = new Stack();
        stack.push("H");
        stack.push("I");
        assertEquals("Stack: [I, H]", stack.toString());
    }
}