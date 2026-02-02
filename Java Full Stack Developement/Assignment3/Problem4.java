public class Problem4 {
    public static void main(String[] args) {

        MyList<Integer> intList = new MyArrayList<>();
        intList.add(10);
        intList.add(20);
        System.out.println(intList.get(0));
        System.out.println(intList.get(1));

        MyList<String> stringList = new MyLinkedList<>();
        stringList.add("Hello");
        stringList.add("World");
        System.out.println(stringList.get(0));
        System.out.println(stringList.get(1));

        MyList<Double> doubleList = new MyArrayList<>();
        doubleList.add(10.5);
        doubleList.add(20.75);
        System.out.println(doubleList.get(0));
        System.out.println(doubleList.get(1));
    }
}
