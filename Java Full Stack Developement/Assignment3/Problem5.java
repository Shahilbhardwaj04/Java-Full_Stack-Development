public class Problem5 {

    public static void main(String[] args) {

        MyList<Integer> a = new MyArrayList<>();
        a.add(10);
        a.add(20);
        a.insert(15, 1);
        System.out.println(a.get(0));
        System.out.println(a.get(1));
        System.out.println(a.get(2));

        MyList<String> b = new MyLinkedList<>();
        b.add("A");
        b.add("B");
        b.insert("C", 1);
        System.out.println(b.get(0));
        System.out.println(b.get(1));
        System.out.println(b.get(2));
    }
}

interface MyList<T> {
    void add(T element);
    void insert(T element, int index);
    T get(int index);
    void delete(int index);
    int size();
    boolean isEmpty();
}

class MyArrayList<T> implements MyList<T> {

    private Object[] data;
    private int size;
    private int capacity;

    public MyArrayList() {
        capacity = 1;
        data = new Object[capacity];
        size = 0;
    }

    public void add(T element) {
        ensureCapacity();
        data[size++] = element;
    }

    public void insert(T element, int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index out of range");
        }
        ensureCapacity();
        for (int i = size; i > index; i--) {
            data[i] = data[i - 1];
        }
        data[index] = element;
        size++;
    }

    @SuppressWarnings("unchecked")
    public T get(int index) {
        if (size == 0) {
            throw new IllegalStateException("List is empty");
        }
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index out of range");
        }
        return (T) data[index];
    }

    public void delete(int index) {
        if (size == 0) {
            throw new IllegalStateException("List is empty");
        }
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index out of range");
        }
        for (int i = index; i < size - 1; i++) {
            data[i] = data[i + 1];
        }
        data[--size] = null;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    private void ensureCapacity() {
        if (size == capacity) {
            capacity *= 2;
            Object[] newData = new Object[capacity];
            for (int i = 0; i < size; i++) {
                newData[i] = data[i];
            }
            data = newData;
        }
    }
}

class MyLinkedList<T> implements MyList<T> {

    private class Node {
        T data;
        Node next;
        Node(T data) {
            this.data = data;
        }
    }

    private Node head;
    private int size;

    public MyLinkedList() {
        head = null;
        size = 0;
    }

    public void add(T element) {
        Node n = new Node(element);
        if (head == null) {
            head = n;
        } else {
            Node t = head;
            while (t.next != null) {
                t = t.next;
            }
            t.next = n;
        }
        size++;
    }

    public void insert(T element, int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index out of range");
        }
        Node n = new Node(element);
        if (index == 0) {
            n.next = head;
            head = n;
        } else {
            Node t = head;
            for (int i = 0; i < index - 1; i++) {
                t = t.next;
            }
            n.next = t.next;
            t.next = n;
        }
        size++;
    }

    public T get(int index) {
        if (size == 0) {
            throw new IllegalStateException("List is empty");
        }
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index out of range");
        }
        Node t = head;
        for (int i = 0; i < index; i++) {
            t = t.next;
        }
        return t.data;
    }

    public void delete(int index) {
        if (size == 0) {
            throw new IllegalStateException("List is empty");
        }
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index out of range");
        }
        if (index == 0) {
            head = head.next;
        } else {
            Node t = head;
            for (int i = 0; i < index - 1; i++) {
                t = t.next;
            }
            t.next = t.next.next;
        }
        size--;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}
