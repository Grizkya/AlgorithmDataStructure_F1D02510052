public class DoubleLinkedList extends AbstractLinkedList {
    private DoubleNode head, tail;

    @Override
    public void addFirst(int data) {
        DoubleNode n = new DoubleNode(data);
        if (head == null) {
            head = tail = n;
        } else {
            n.next = head;
            head.prev = n;
            head = n;
        }
        size++;
    }

    @Override
    public void addMiddle(int data) {
        if (head == null) {
            addFirst(data);
            return;
        }
        DoubleNode slow = head, fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = (DoubleNode) slow.next;
            fast = (DoubleNode) fast.next.next;
        }
        DoubleNode n = new DoubleNode(data);
        n.next = slow.next;
        n.prev = slow;
        if (slow.next != null) ((DoubleNode) slow.next).prev = n;
        else tail = n;
        slow.next = n;
        size++;
    }

    @Override
    public void addLast(int data) {
        DoubleNode n = new DoubleNode(data);
        if (tail == null) {
            head = tail = n;
        } else {
            tail.next = n;
            n.prev = tail;
            tail = n;
        }
        size++;
    }

    @Override
    public void removeFirst(int data) {
        if (head != null && head.data == data) unlink(head);
    }

    @Override
    public void removeMiddle(int data) {
        if (head == null) return;
        DoubleNode slow = head, fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = (DoubleNode) slow.next;
            fast = (DoubleNode) fast.next.next;
        }
        if (slow.data == data) unlink(slow);
    }

    @Override
    public void removeLast(int data) {
        if (tail != null && tail.data == data) unlink(tail);
    }

    @Override
    public void remove(int data) {
        DoubleNode cur = head;
        while (cur != null && cur.data != data) cur = (DoubleNode) cur.next;
        if (cur == null) return;
        unlink(cur);
    }

    private void unlink(DoubleNode cur) {
        if (cur.prev != null) cur.prev.next = cur.next;
        else head = (DoubleNode) cur.next;

        if (cur.next != null) ((DoubleNode) cur.next).prev = cur.prev;
        else tail = cur.prev;

        size--;
    }

    @Override
    public boolean contains(int data) {
        for (DoubleNode cur = head; cur != null; cur = (DoubleNode) cur.next)
            if (cur.data == data) return true;
        return false;
    }

    @Override
    public void display() {
        StringBuilder sb = new StringBuilder("null <-> ");
        for (DoubleNode cur = head; cur != null; cur = (DoubleNode) cur.next)
            sb.append(cur.data).append(" <-> ");
        System.out.println(sb.append("null"));
    }

    public void displayBackward() {
        StringBuilder sb = new StringBuilder("tail -> ");
        for (DoubleNode cur = tail; cur != null; cur = cur.prev)
            sb.append(cur.data).append(" -> ");
        System.out.println(sb.append("null"));
    }

    public static void main(String[] args) {
        System.out.println("DOUBLE LINKED LIST");
        DoubleLinkedList list = new DoubleLinkedList();
        list.addLast(20);
        list.addLast(30);
        list.addFirst(10);
        list.addLast(40);
        list.display();
        list.displayBackward();
        System.out.println("Ukuran: " + list.size());
        System.out.println("Ada 30? " + list.contains(30));
        list.remove(20);
        System.out.print("Setelah remove(20)       : ");
        list.display();

        list.addMiddle(25);
        System.out.print("Setelah addMiddle(25)    : ");
        list.display();
        list.removeFirst(10);
        System.out.print("Setelah removeFirst(10)  : ");
        list.display();
        list.removeLast(40);
        System.out.print("Setelah removeLast(40)   : ");
        list.display();
        list.removeMiddle(30);
        System.out.print("Setelah removeMiddle(30) : ");
        list.display();
        list.displayBackward();
    }
}

