public class GenericStack<T> {

    private T[] stack;
    private int top;
    private int capacity;

    public GenericStack(int size) {
        capacity = size;
        stack = (T[]) new Object[size];
        top = -1;
    }

    public void push(T item) {
        if (top == capacity - 1) {
            throw new RuntimeException("Stack is full");
        }
        stack[++top] = item;
    }

    public T pop() {
        if (top == -1) {
            throw new RuntimeException("Stack is empty");
        }
        return stack[top--];
    }

    public T peek() {
        if (top == -1) {
            throw new RuntimeException("Stack is empty");
        }
        return stack[top];
    }
}