public class SingleLinkedList extends AbstractLinkedList {
    private Node head;

    public Node getHead() {
        return head;
    }

    public void setHead(Node head) {
        this.head = head;
    }

    @Override
    public void addFirst(int data) {
        Node n = new Node(data);
        n.next = head;
        head = n;
        size++;
    }

    @Override
    public void addMiddle(int data) {
        if (head == null) {
            addFirst(data);
            return;
        }
        Node slow = head, fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        Node n = new Node(data);
        n.next = slow.next;
        slow.next = n;
        size++;
    }

    @Override
    public void addLast(int data) {
        Node n = new Node(data);
        if (head == null) {
            head = n;
        } else {
            Node cur = head;
            while (cur.next != null) cur = cur.next;
            cur.next = n;
        }
        size++;
    }

    @Override
    public void removeFirst(int data) {
        if (head != null && head.data == data) {
            head = head.next;
            size--;
        }
    }

    @Override
    public void removeMiddle(int data) {
        if (head == null) return;
        Node prev = null, slow = head, fast = head;
        while (fast.next != null && fast.next.next != null) {
            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }
        if (slow.data != data) return;
        if (prev == null) head = head.next;
        else prev.next = slow.next;
        size--;
    }

    @Override
    public void removeLast(int data) {
        if (head == null) return;
        if (head.next == null) {
            if (head.data == data) {
                head = null;
                size--;
            }
            return;
        }
        Node cur = head;
        while (cur.next.next != null) cur = cur.next;
        if (cur.next.data == data) {
            cur.next = null;
            size--;
        }
    }

    @Override
    public void remove(int data) {
        if (head == null) return;
        if (head.data == data) {
            head = head.next;
            size--;
            return;
        }
        Node cur = head;
        while (cur.next != null && cur.next.data != data) cur = cur.next;
        if (cur.next == null) return;
        cur.next = cur.next.next;
        size--;
    }

    @Override
    public boolean contains(int data) {
        for (Node cur = head; cur != null; cur = cur.next)
            if (cur.data == data) return true;
        return false;
    }

    @Override
    public void display() {
        StringBuilder sb = new StringBuilder("head -> ");
        for (Node cur = head; cur != null; cur = cur.next)
            sb.append(cur.data).append(" -> ");
        System.out.println(sb.append("null"));
    }

    public static void main(String[] args) {
        System.out.println("SINGLE LINKED LIST");
        SingleLinkedList list = new SingleLinkedList();
        list.addLast(20);
        list.addLast(30);
        list.addFirst(10);
        list.addLast(40);
        list.display();
        System.out.println("Ukuran: " + list.size());
        System.out.println("Ada 30? " + list.contains(30));
        list.remove(30);
        list.display();
        list.remove(99);
        list.display();

        list.addMiddle(25);
        System.out.print("Setelah addMiddle(25): ");
        list.display();
        list.removeMiddle(20);
        System.out.print("Setelah removeMiddle(20): ");
        list.display();
        list.removeFirst(10);
        System.out.print("Setelah removeFirst(10): ");
        list.display();
        list.removeLast(40);
        System.out.print("Setelah removeLast(40): ");
        list.display();
    }
}

