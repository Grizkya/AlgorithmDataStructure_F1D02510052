public class BubbleSort extends Sorter {
    @Override
    public String getName() { return "Bubble Sort"; }

    @Override
    public void sort(SingleLinkedList list) {
        Node head = list.getHead();
        if (head == null) return;
        Node last = null;
        boolean swapped = true;
        while (swapped && head.next != last) {
            swapped = false;
            Node cur = head;
            while (cur.next != last) {
                comparisons++;
                if (cur.data > cur.next.data) {
                    swap(cur, cur.next);
                    swapped = true;
                }
                cur = cur.next;
            }
            last = cur;
        }
    }
}

// buble -> banding 2 kondisi
