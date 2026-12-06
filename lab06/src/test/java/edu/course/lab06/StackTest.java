package edu.course.lab06;

import org.junit.jupiter.api.Test;
import java.util.NoSuchElementException;
import static org.junit.jupiter.api.Assertions.*;

class StackTest {

    @Test
    void newStackIsEmpty() {
        assertTrue(new Stack<String>().isEmpty());
    }

    @Test
    void pushIncreasesSizeAndPeekReturnsLast() {
        Stack<String> s = new Stack<>();
        s.push("a");
        s.push("b");
        assertEquals(2, s.size());
        assertEquals("b", s.peek());
    }

    @Test
    void popReturnsInLifoOrder() {
        Stack<Integer> s = new Stack<>();
        s.push(1);
        s.push(2);
        assertEquals(2, s.pop());
        assertEquals(1, s.pop());
        assertTrue(s.isEmpty());
    }

    @Test
    void popAndPeekOnEmptyThrow() {
        Stack<String> s = new Stack<>();
        assertThrows(NoSuchElementException.class, s::pop);
        assertThrows(NoSuchElementException.class, s::peek);
    }

    @Test
    void nullIsRejected() {
        Stack<String> s = new Stack<>();
        assertThrows(NullPointerException.class, () -> s.push(null));
    }
}