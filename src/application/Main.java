package application;

import model.util.Stack;

public class Main {
    public static void main(String[] args){
        
        Stack<String> stack = new Stack<>(3);
        System.out.println("Is stack is empty? " + stack.isEmpty());
        System.out.println("Is the stack full? " + stack.isFull());
        System.out.println("Stack count: " + stack.count());
        System.out.println("Top: " + stack.getTop());
        //System.out.println("First element on the stack: " + stack.peek()); # Throws EmptyStackException correctly

        stack.push("Maria");
        stack.push("João");
        stack.push("Ana");

        System.out.println("\nTop: " + stack.getTop());
        System.out.println("First element on the stack: " + stack.peek());
        System.out.println("Is stack is empty? " + stack.isEmpty());
        System.out.println("Stack count: " + stack.count());
        System.out.println("Is the stack full? " + stack.isFull() + "\n");
        /*while (!stack.isEmpty()) {
            String item = stack.pop();
            System.out.println(item);
        }*/
        stack.clear();
        System.out.println("Is stack is empty? " + stack.isEmpty());
        System.out.println("Stack count: " + stack.count());
        System.out.println("Is the stack full? " + stack.isFull() + "\n");
    }
}
