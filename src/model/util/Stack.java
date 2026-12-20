package model.util;

import java.util.EmptyStackException;

public class Stack<T> {

    private int size;
    private T[] array;
    private int top;

    @SuppressWarnings("unchecked")
    public Stack(){
        this.size = 100;
        this.array = (T[]) new Object[this.size];
        this.top = -1;
    }
    
    @SuppressWarnings("unchecked")
    public Stack(int size){
        this.size = size;
        this.array = (T[]) new Object[size];
        this.top = -1;
    }

    public void push(T item){
        if(!this.isFull()){
            this.setTop(this.top + 1);
            this.getArray()[this.getTop()] = item;
            return;
        }
        throw new StackOverflowError("Stack is full");
    }

    public T peek(){
         if(this.isEmpty()){
            throw new EmptyStackException();
        }
        return this.getArray()[this.getTop()];
    }

    public T pop(){
        if(this.isEmpty()){
            throw new EmptyStackException();
        }
        T item = this.getArray()[this.getTop()];
        this.setTop(this.top - 1);
        return item;
    }

    public int count(){
        return this.getTop() + 1;
    }

    public boolean isEmpty(){
        return (this.getTop() == -1);
    }

    public boolean isFull(){
        return (this.getTop() == this.getSize() - 1);
    }

    public int getSize() {
        return size;
    }

    private void setSize(int size) {
        this.size = size;
    }

    public T[] getArray() {
        return array;
    }

    private void setArray(T[] array) {
        this.array = array;
    }

    public int getTop() {
        return top;
    }

    private void setTop(int top) {
        this.top = top;
    }

    
}
