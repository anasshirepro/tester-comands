package stringArrayStack;


import java.util.Arrays;
import java.util.EmptyStackException;

public class ArrayStack {
    private static final int DEFAULT = 4;
    private int top;
    private String[] stack;

    ArrayStack() {
        this(DEFAULT);
    }

    ArrayStack(int initial) {
        top = 0;
        stack = new String[initial];
    }

    public void push(String element) {
        if (size() == stack.length)
            expand();
        stack[top] = element;
        top++;
    }

    public void expand() {
        stack = Arrays.copyOf(stack, stack.length * 2);
    }

    public String pop() throws EmptyStackException {
        if (isempty())
            throw new EmptyStackException();
        top--;
        String out = stack[top];
        stack[top] = null;
        return out;
    }

    public String peek() {
        if (isempty())
            throw new EmptyStackException();
        return stack[top - 1];
    }

    public void display() {
        if (isempty())
            throw new EmptyStackException();
        System.out.println("Stack Elements: ");
        for (int i = 0; i < top; i++)
            System.out.println(stack[i] + " ");
        System.out.println();
    }

    public boolean isempty() {
        return top == 0;
    }

    public int size() {
        return top;
    }
}
