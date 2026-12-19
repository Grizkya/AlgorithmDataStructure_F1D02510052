// FIFO
public class Queue {
    private Node tail;
    private int size;

    public int size() { return size; }

    public boolean isEmpty() { return tail == null; }

    public void enqueue(int data) {
        Node n = new Node(data);
        if (tail == null) {
            n.next = n;
        } else {
            n.next = tail.next;
            tail.next = n;
        }
        tail = n;
        size++;
    }

    public int dequeue() {
        if (isEmpty()) throw new IllegalStateException("Queue kosong");
        Node front = tail.next;
        int data = front.data;
        if (size == 1) tail = null;
        else tail.next = front.next;
        size--;
        return data;
    }

    public int peek() {
        if (isEmpty()) throw new IllegalStateException("Queue kosong");
        return tail.next.data;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Queue (FRONT di kiri): (kosong)");
            return;
        }
        StringBuilder sb = new StringBuilder("Queue (FRONT di kiri): ");
        Node cur = tail.next;
        for (int i = 0; i < size; i++, cur = cur.next)
            sb.append(cur.data).append(" -> ");
        System.out.println(sb.append("(kembali ke front)"));
    }

    public static void main(String[] args) {
        System.out.println("=== QUEUE (circular linked list) ===");
        Queue q = new Queue();
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.display();
        System.out.println("Peek    : " + q.peek());
        System.out.println("Dequeue : " + q.dequeue());
        q.enqueue(40);
        q.display();
        System.out.println("Ukuran: " + q.size());
        System.out.println("Kosong? " + q.isEmpty());
    }
}

