package application;

import model.util.Stack;

public class Main {
    public static void main(String[] args){
        
        Stack<Integer> stack = new Stack<>();
        stack.push(2);
        System.out.println(stack.getTop());
    }
}
