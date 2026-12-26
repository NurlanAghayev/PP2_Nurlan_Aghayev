import java.util.ArrayList;
import java.util.EmptyStackException;
import java.util.List;

class GenericStack<T> {
    private final List<T> items = new ArrayList<>();
    private final int capacity;

    public GenericStack(int capacity) { this.capacity = capacity; }

    public void push(T item) {
        if (items.size() >= capacity) throw new IllegalStateException("Stack is full");
        items.add(item);
    }

    public T pop() {
        if (items.isEmpty()) throw new EmptyStackException();
        return items.remove(items.size() - 1);
    }

    public T peek() {
        if (items.isEmpty()) throw new EmptyStackException();
        return items.get(items.size() - 1);
    }

    public boolean isEmpty() { return items.isEmpty(); }
}

public class GenericStackDemo {
    public static void main(String[] args) {
        GenericStack<String> stack = new GenericStack<>(2);
        stack.push("A");
        stack.push("B");
        System.out.println("Top: " + stack.peek());
        System.out.println("Pop: " + stack.pop());
        System.out.println("Pop: " + stack.pop());
        try {
            stack.pop();
        } catch (EmptyStackException e) {
            System.out.println("Caught EmptyStackException on pop()");
        }
    }
}
