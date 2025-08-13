package com.assignment;
import java.util.Stack;

public class StackSequence {
    public static boolean isSequenceInStack(Stack<Integer> stack, int[] sequence) {
        
        if (sequence.length == 0) return true;

        Stack<Integer> tempStack = new Stack<>();
        int sequenceIndex = 0;

        while (!stack.isEmpty()) {
            int currentStackElement = stack.pop();

            if (currentStackElement == sequence[sequenceIndex]) {
                sequenceIndex++;
            } else {
                
                while (!tempStack.isEmpty()) {
                    stack.push(tempStack.pop());
                }
               
                sequenceIndex = 0;
            }

           
            if (sequenceIndex == sequence.length) {
                return true;
            }

            
            tempStack.push(currentStackElement);
        }

        
        return false;
    }

    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        stack.push(4);
        stack.push(2);
        stack.push(3);
        stack.push(1);

        int[] sequence = {2, 3};

        boolean sequenceFound = isSequenceInStack(stack, sequence);
        System.out.println("Sequence found in stack: " + sequenceFound);
    }
}