public abstract class AbstractLinkedList {
    protected int size;

    public int size() { return size; }

    public boolean isEmpty() { return size == 0; }

    public abstract void addFirst(int data);
    public abstract void addMiddle(int data);
    public abstract void addLast(int data);

    public abstract void removeFirst(int data);
    public abstract void removeMiddle(int data);
    public abstract void removeLast(int data);
    public abstract void remove(int data);

    public abstract boolean contains(int data);
    public abstract void display();
}

