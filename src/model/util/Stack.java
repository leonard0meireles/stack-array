package model.util;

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
    
    
}
