package application;

import model.util.Stack;

public class Main {
    public static void main(String[] args){
        
        Stack<String> stack = new Stack<>(10);
        System.out.println("Is stack is empty? " + stack.isEmpty());
        System.out.println("Top: " + stack.getTop());

        stack.push("Maria");
        stack.push("João");
        stack.push("Ana");

        System.out.println("\nTop: " + stack.getTop());
        System.out.println("Is stack is empty? " + stack.isEmpty());
        while (!stack.isEmpty()) {
            String item = stack.pop();
            System.out.println(item);
        }
    }
}
