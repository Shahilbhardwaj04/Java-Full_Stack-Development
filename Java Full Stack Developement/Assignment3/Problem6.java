public class Problem6 {

    public static void main(String[] args) {

        MyList<Integer> arrayList = new MyArrayList<>();
        MyList<String> linkedList = new MyLinkedList<>();

        testList(arrayList, 10, 20, 30);
        System.out.println();
        testList(linkedList, "X", "Y", "Z");
    }

    public static <T> void testList(MyList<T> list, T a, T b, T c) {

        try {
            list.add(a);
            list.add(b);
            list.insert(c, 1);

            System.out.println(list.get(0));
            System.out.println(list.get(1));
            System.out.println(list.get(2));

            list.delete(1);
            System.out.println("Size: " + list.size());

            list.get(10);

        } catch (IndexOutOfBoundsException e) {
            System.out.println("Caught Exception: " + e.getMessage());
        } catch (IllegalStateException e) {
            System.out.println("Caught Exception: " + e.getMessage());
        } finally {
            System.out.println("Execution completed");
        }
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
