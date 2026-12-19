public class QuickSort extends Sorter {
    private Node prevOfPivot;

    @Override
    public String getName() { return "Quick Sort"; }

    @Override
    public void sort(SingleLinkedList list) {
        Node head = list.getHead();
        if (head == null) return;
        Node last = head;
        while (last.next != null) last = last.next;
        quickSort(head, last);
    }

    private void quickSort(Node start, Node end) {
        if (start == null || end == null || start == end) return;
        Node pivot = partition(start, end);
        Node before = prevOfPivot;
        if (before != null && pivot != start) quickSort(start, before);
        if (pivot != end) quickSort(pivot.next, end);
    }

    private Node partition(Node start, Node end) {
        int pivotValue = end.data;
        Node prev = null;
        Node pIndex = start;
        for (Node cur = start; cur != end; cur = cur.next) {
            comparisons++;
            if (cur.data <= pivotValue) {
                swap(pIndex, cur);
                prev = pIndex;
                pIndex = pIndex.next;
            }
        }
        swap(pIndex, end);
        prevOfPivot = prev;
        return pIndex;
    }
}

// quick -> i j . . . . pivot [(temporary)] kalo j < pivot, i maju, lalu tukar (simpan di temporary yeah u know), setelah sampe pivot tukar dengan i, bagi jadi kiri dan kanan, dst