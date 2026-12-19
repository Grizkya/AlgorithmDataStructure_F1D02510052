public class SelectionSort extends Sorter {
    @Override
    public String getName() { 
        return "Selection Sort"; 
    }

    @Override
    public void sort(SingleLinkedList list) {
        for (Node i = list.getHead(); i != null && i.next != null; i = i.next) {
            Node min = i;
            for (Node j = i.next; j != null; j = j.next) {
                comparisons++;
                if (j.data < min.data) min = j;
            }
            swap(i, min);
        }
    }
}

// selection -> ngecek semua cari yang paling kecil