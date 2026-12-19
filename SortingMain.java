public class SortingMain {
    public static void main(String[] args) {
        int[] data = {64, 25, 12, 22, 11, 90};
 
        Sorter[] sorters = {
            new BubbleSort(), new SelectionSort(), new InsertionSort(), new ShellSort(), new MergeSort(), new QuickSort()
        };
 
        for (Sorter s : sorters) {
            s.demo(data);
            System.out.println();
        }
    }
}

