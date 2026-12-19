package application;

import model.util.Stack;

public class Main {
    public static void main(String[] args){
        
        Stack<Integer> stack = new Stack<>();
        stack.push(2);
        stack.push(4);
        stack.push(6);
        System.out.println(stack.getTop());
        System.out.println(stack.pop());
        System.out.println("New top: " + stack.getTop());
    }
}
