# AlgorithmDataStructure
Repository ini berisi kumpulan kode program menggunakan bahasa Java yang mencakup berbagai materi Algoritma dan Struktur Data.

## Materi

### 1. Inheritance

Implementasi konsep pewarisan (inheritance) menggunakan class sepeda.

`Sepeda.java` - Class induk sepeda.

`SpdManual.java` - Class turunan untuk sepeda manual.

`SpdAnak.java` - Class turunan untuk sepeda anak.

### 2. Linked List

Implementasi beberapa jenis struktur data Linked List dengan data bertipe int.

`Node.java` - Class node untuk menyimpan data dan penunjuk ke node berikutnya.

`AbstractLinkedList.java` - Kelas abstrak yang menjadi kerangka semua jenis linked list.

`SingleLinkedList.java` - Single Linked List, setiap node hanya punya penunjuk next.

`DoubleNode.java` - Class node untuk Double Linked List, menambah penunjuk prev.

`DoubleLinkedList.java` - Double Linked List, setiap node punya penunjuk next dan prev.

`CircularLinkedList.java` - Circular Linked List, node terakhir terhubung kembali ke node pertama.

### 3. Stack

Implementasi struktur data Stack dengan prinsip LIFO (Last In, First Out).

`Stack.java` - Stack berbasis node, dengan operasi push, pop, dan peek.

### 4. Queue

Implementasi struktur data Queue dengan prinsip FIFO (First In, First Out).

`Queue.java` - Queue berbasis circular linked list, dengan operasi enqueue, dequeue, dan peek.

### 5. Infix to Postfix

Konversi ekspresi matematika dari bentuk infix ke postfix dengan memanfaatkan struktur data Stack.

`InfixToPostfix.java` - Mengubah infix menjadi postfix, dengan Stack menampung operator dan tanda kurung.

### 6. Sorting

Implementasi berbagai algoritma pengurutan data pada Single Linked List.

`Sorter.java` - Class abstrak pendukung sorting, mencatat jumlah perbandingan, pertukaran, dan waktu eksekusi.

`BubbleSort.java` - Bubble Sort.

`InsertionSort.java` - Insertion Sort.

`MergeSort.java` - Merge Sort.

`QuickSort.java` - Quick Sort.

`SelectionSort.java` - Selection Sort.

`ShellSort.java` - Shell Sort.

`SortingMain.java` - Class utama untuk menjalankan semua algoritma sorting.

### 7. Tree

Implementasi struktur data Tree yang memiliki hubungan antar-node secara hierarkis.

`BinaryTree.java` - Implementasi Binary Tree dengan traversal inorder, preorder, postorder, dan level order.

`TreeNode.java` - Class node pada Tree, menyimpan data serta anak kiri dan kanan.

### 8. Binary Search Tree

Implementasi struktur data Binary Search Tree (BST), yaitu tree yang memiliki aturan pengurutan nilai pada setiap node.

`BinarySearchTree.java` - BST dengan operasi insert, search, delete, min, dan max. Nilai lebih kecil di kiri, lebih besar di kanan.

## Cara Menjalankan

1. Simpan semua file dalam satu folder.

2. Buka terminal/CMD dan masuk ke folder tersebut:

3. Kompilasi semua file sekaligus:
```bash
   javac *.java
```

4. Jalankan program:
```bash
   java NamaClass
```

## Identitas
| | |
|---|---|
| **Nama** | Ghaitsa Rizky Amalia |
| **NIM** | F1D02510052 |
| **Kelas** | B |
