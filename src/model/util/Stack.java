package model.util;

import java.util.Arrays;
import java.util.EmptyStackException;

/**
 * Stack implemented by the {@code author} to study and understand Data
 * Structures.
 * 
 * @param <T> the type of the elements
 * @author Leonardo
 * @since 12-19-2026
 */
public class Stack<T> {

    private int size;
    private T[] array;
    private int top;

    /**
     * Initialize a new instance of Stack by default of {@code size} equals to
     * {@code 100}.
     * 
     */
    @SuppressWarnings("unchecked")
    public Stack() {
        this.size = 100;
        this.array = (T[]) new Object[this.size];
        this.top = -1;
    }

    /**
     * Initialize a new instance of Stack by with variable {@code size} defined on
     * the param {@code size}.
     * 
     * @param size the new size of the stack
     */
    @SuppressWarnings("unchecked")
    public Stack(int size) {
        this.size = size;
        this.array = (T[]) new Object[size];
        this.top = -1;
    }

    /**
     * To stack the {@code item} on the Stack. Throws {@code StackOverflowError} if
     * the stack is full.
     * 
     * @param item to be stack
     * @throws IllegalStateException if the stack is full
     */
    public void push(T item) {
        if (!this.isFull()) {
            this.setTop(this.top + 1);
            this.getArray()[this.getTop()] = item;
            return;
        }
        throw new IllegalStateException("Stack is full");
    }

    /**
     * Returns the first element of the stack, otherwise, at the {@code top} of the
     * stack without unstacking it. Throws {@code EmptyStackException} if stack is
     * empty.
     * 
     * @return T item at the {@code top}
     * @throws EmptyStackException if the stack is empty
     */
    public T peek() {
        if (this.isEmpty()) {
            throw new EmptyStackException();
        }
        return this.getArray()[this.getTop()];
    }

    /**
     * Unstack the first item from the stack, otherwise, the item at the {@code top}
     * and return it. Throws {@code EmptyStackException} if stack is empty.
     * 
     * @return T item unstacked from the {@code top}
     * @throws EmptyStackException if the stack is empty
     */
    public T pop() {
        if (this.isEmpty()) {
            throw new EmptyStackException();
        }
        T item = this.getArray()[this.getTop()];
        array[top] = null;
        this.setTop(this.top - 1);
        return item;
    }

    /**
     * Returns the number of {@code items} does the stack contains.
     * 
     * @return the number of {@code items} does the stack contains
     */
    public int count() {
        return this.getTop() + 1;
    }

    /**
     * Returns if the stack is empty.
     * 
     * @return if the stack is empty
     */
    public boolean isEmpty() {
        return (this.getTop() == -1);
    }

    /**
     * Returns if the stack is full.
     * 
     * @return if the stack is full
     */
    public boolean isFull() {
        return (this.getTop() == this.getSize() - 1);
    }

    public int getSize() {
        return size;
    }

    private void setSize(int size) {
        this.size = size;
    }
    /**
     * Remove all the elements of the stack. The stack will be empty after this call returns. 
     */
    public void clear(){
        Arrays.fill(array, 0, top + 1, null);
    }

    private T[] getArray() {
        return array;
    }

    private void setArray(T[] array) {
        this.array = array;
    }

    private int getTop() {
        return top;
    }

    private void setTop(int top) {
        this.top = top;
    }

}
