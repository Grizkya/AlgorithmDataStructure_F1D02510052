public abstract class Sorter {
    protected int comparisons;
    protected int exchanges;
    protected long timeNanos;

    public abstract String getName();

    public abstract void sort(SingleLinkedList list);

    public int getComparisons() { 
        return comparisons; 
    }

    public int getExchanges() { 
        return exchanges; 
    }

    public long getTimeNanos() { 
        return timeNanos; 
    }

    public void resetCounters() {
        comparisons = 0;
        exchanges = 0;
        timeNanos = 0;
    }

    public void sortCount(SingleLinkedList list) {
        resetCounters();
        long start = System.nanoTime();
        sort(list);
        timeNanos = System.nanoTime() - start;
    }

    protected void swap(Node a, Node b) {
        if (a == b) return;
        int t = a.data;
        a.data = b.data;
        b.data = t;
        exchanges++;
    }

    protected SingleLinkedList buildList(int[] data) {
        SingleLinkedList list = new SingleLinkedList();
        for (int i = data.length - 1; i >= 0; i--) list.addFirst(data[i]);
        return list;
    }

    public void demo(int[] input) {
        SingleLinkedList list = buildList(input);
        System.out.println("=== " + getName() + " ===");
        System.out.print("Sebelum     : ");
        list.display();
        sortCount(list);
        System.out.print("Sesudah     : ");
        list.display();
        System.out.println("Perbandingan: " + comparisons);
        System.out.println("Pertukaran  : " + exchanges);
        System.out.println("Waktu       : " + timeNanos + " ns (" + String.format("%.4f", timeNanos / 1000000.0) + " ms)");
    }
}

