public class MergeSort extends Sorter {
    @Override
    public String getName() { return "Merge Sort"; }

    @Override
    public void sort(SingleLinkedList list) {
        list.setHead(mergeSort(list.getHead()));
    }

    private Node mergeSort(Node head) {
        if (head == null || head.next == null) return head;
        Node slow = head, fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        Node second = slow.next;
        slow.next = null;
        Node left = mergeSort(head);
        Node right = mergeSort(second);
        return merge(left, right);
    }

    private Node merge(Node a, Node b) {
        Node dummy = new Node(0);
        Node tail = dummy;
        while (a != null && b != null) {
            comparisons++;
            if (a.data <= b.data) {
                tail.next = a;
                a = a.next;
            } else {
                tail.next = b;
                b = b.next;
            }
            tail = tail.next;
            exchanges++;
        }
        tail.next = (a != null) ? a : b;
        return dummy.next;
    }
}

