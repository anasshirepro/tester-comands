package stringArrayStack;

public class Tester {
    public static void main(String[] args) {
        ArrayStack stack1 = new ArrayStack(4);
        stack1.push("bariis");
        stack1.push("baasto");
        stack1.push("cambo");
        stack1.push("baradho");
        stack1.push("basal");


        stack1.display();

        System.out.println("-----------------------");

        String out = stack1.pop();
        System.out.println("Removed element: " + out);
        System.out.println("The last element: " + stack1.peek());
        System.out.println("The size of the stack: " + stack1.size());
        System.out.println("Is the stack empty? " + stack1.isempty());
    }

}
