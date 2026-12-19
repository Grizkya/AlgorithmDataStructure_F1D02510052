public class InsertionSort extends Sorter {
    @Override
    public String getName() { return "Insertion Sort"; }

    @Override
    public void sort(SingleLinkedList list) {
        Node head = list.getHead();
        if (head == null) return;
        for (Node cur = head.next; cur != null; cur = cur.next) {
            int key = cur.data;
            Node p = head;
            while (p != cur) {
                comparisons++;
                if (p.data > key) break;
                p = p.next;
            }
            if (p == cur) continue;
            int temp = key;
            Node x = p;
            while (x != cur.next) {
                int t = x.data;
                x.data = temp;
                temp = t;
                exchanges++;
                x = x.next;
            }
        }
    }
}

// insertion -> 2 awal lalu seterusnya ke kiri