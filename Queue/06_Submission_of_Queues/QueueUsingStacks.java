import java.util.*;

public class QueueUsingStacks {
    private Stack<Integer> input = new Stack<>();
    private Stack<Integer> output = new Stack<>();

    public void enqueue(int value) {
        input.push(value);
    }

    public int dequeue() {
        moveIfNeeded();
        if (output.isEmpty()) throw new NoSuchElementException("Queue is empty");
        return output.pop();
    }

    public int peek() {
        moveIfNeeded();
        if (output.isEmpty()) throw new NoSuchElementException("Queue is empty");
        return output.peek();
    }

    public boolean isEmpty() {
        return input.isEmpty() && output.isEmpty();
    }

    private void moveIfNeeded() {
        if (output.isEmpty()) {
            while (!input.isEmpty()) output.push(input.pop());
        }
    }

    public static void main(String[] args) {
        QueueUsingStacks q = new QueueUsingStacks();
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        System.out.println(q.dequeue()); // 10
        System.out.println(q.peek());    // 20
    }
}
