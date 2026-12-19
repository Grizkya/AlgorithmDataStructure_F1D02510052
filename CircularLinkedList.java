public class CircularLinkedList extends AbstractLinkedList {
    private Node tail;

    @Override
    public void addFirst(int data) {
        Node n = new Node(data);
        if (tail == null) {
            tail = n;
            n.next = n;
        } else {
            n.next = tail.next;
            tail.next = n;
        }
        size++;
    }

    @Override
    public void addMiddle(int data) {
        if (tail == null) {
            addFirst(data);
            return;
        }
        Node slow = tail.next;
        for (int i = 0; i < (size - 1) / 2; i++) slow = slow.next;
        Node n = new Node(data);
        n.next = slow.next;
        slow.next = n;
        if (slow == tail) tail = n;
        size++;
    }

    @Override
    public void addLast(int data) {
        addFirst(data);
        tail = tail.next;
    }

    @Override
    public void removeFirst(int data) {
        if (tail == null || tail.next.data != data) return;
        if (size == 1) tail = null;
        else tail.next = tail.next.next;
        size--;
    }

    @Override
    public void removeMiddle(int data) {
        if (tail == null) return;
        Node prev = tail, cur = tail.next;
        for (int i = 0; i < (size - 1) / 2; i++) {
            prev = cur;
            cur = cur.next;
        }
        if (cur.data != data) return;
        if (size == 1) {
            tail = null;
        } else {
            prev.next = cur.next;
            if (cur == tail) tail = prev;
        }
        size--;
    }

    @Override
    public void removeLast(int data) {
        if (tail == null || tail.data != data) return;
        if (size == 1) {
            tail = null;
        } else {
            Node prev = tail.next;
            while (prev.next != tail) prev = prev.next;
            prev.next = tail.next;
            tail = prev;
        }
        size--;
    }

    @Override
    public void remove(int data) {
        if (tail == null) return;
        Node prev = tail, cur = tail.next;
        for (int i = 0; i < size; i++) {
            if (cur.data == data) {
                if (size == 1) {
                    tail = null;
                } else {
                    prev.next = cur.next;
                    if (cur == tail) tail = prev;
                }
                size--;
                return;
            }
            prev = cur;
            cur = cur.next;
        }
    }

    @Override
    public boolean contains(int data) {
        if (tail == null) return false;
        Node cur = tail.next;
        for (int i = 0; i < size; i++, cur = cur.next)
            if (cur.data == data) return true;
        return false;
    }

    @Override
    public void display() {
        if (tail == null) {
            System.out.println("(kosong)");
            return;
        }
        StringBuilder sb = new StringBuilder();
        Node cur = tail.next;
        for (int i = 0; i < size; i++, cur = cur.next)
            sb.append(cur.data).append(" -> ");
        System.out.println(sb.append("(kembali ke head)"));
    }

    public static void main(String[] args) {
        System.out.println("CIRCULAR LINKED LIST");
        CircularLinkedList list = new CircularLinkedList();
        list.addLast(20);
        list.addLast(30);
        list.addFirst(10);
        list.addLast(40);
        list.display();
        System.out.println("Ukuran: " + list.size());
        System.out.println("Ada 40? " + list.contains(40));
        list.remove(40);
        list.remove(10);
        System.out.print("Setelah remove(40, 10)    : ");
        list.display();

        list.addMiddle(25);
        System.out.print("Setelah addMiddle(25)     : ");
        list.display();
        list.removeFirst(20);
        System.out.print("Setelah removeFirst(20)   : ");
        list.display();
        list.removeLast(30);
        System.out.print("Setelah removeLast(30)    : ");
        list.display();
        list.removeMiddle(25);
        System.out.print("Setelah removeMiddle(25)  : ");
        list.display();
    }
}

