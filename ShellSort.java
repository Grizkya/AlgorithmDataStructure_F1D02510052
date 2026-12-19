public class ShellSort extends Sorter {
    @Override
    public String getName() { return "Shell Sort"; }

    private Node nodeAt(Node head, int index) {
        Node cur = head;
        for (int i = 0; i < index; i++) cur = cur.next;
        return cur;
    }

    @Override
    public void sort(SingleLinkedList list) {
        Node head = list.getHead();
        int n = list.size();
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                int temp = nodeAt(head, i).data;
                int j = i;
                while (j >= gap) {
                    Node back = nodeAt(head, j - gap);
                    comparisons++;
                    if (back.data <= temp) break;
                    nodeAt(head, j).data = back.data;
                    exchanges++;
                    j -= gap;
                }
                nodeAt(head, j).data = temp;
            }
        }
    }
}

// shell -> ngecek bagi 2 terus -1 tukar²