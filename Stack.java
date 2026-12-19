// LIFO 
public class Stack {
    private Node top;
    private int size;
 
    public int size() { return size; }
 
    public boolean isEmpty() { return top == null; }
 
    public void push(int data) {
        Node n = new Node(data);
        n.next = top;
        top = n;
        size++;
    }
 
    public int pop() { 
        if (isEmpty()) throw new IllegalStateException("Stack kosong");
        int data = top.data;
        top = top.next;
        size--;
        return data;
    }
 
    public int peek() {
        if (isEmpty()) throw new IllegalStateException("Stack kosong");
        return top.data;
    }
 
    public void display() {
        StringBuilder sb = new StringBuilder("Stack (TOP di kiri): top -> ");
        for (Node cur = top; cur != null; cur = cur.next)
            sb.append(cur.data).append(" -> ");
        System.out.println(sb.append("null"));
    }

    public static void main(String[] args) {
        System.out.println("=== STACK (single linked list) ===");
        Stack s = new Stack();
        s.push(10);
        s.push(20);
        s.push(30);
        s.display();
        System.out.println("Peek  : " + s.peek());
        System.out.println("Pop   : " + s.pop());
        s.display();
        System.out.println("Ukuran: " + s.size());
        System.out.println("Kosong? " + s.isEmpty());
    }
}
