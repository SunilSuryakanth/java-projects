package DynamicArray;

public class DynamicArray {
    int size;
    int capacity = 10;
    Object arr[];
    DynamicArray() {
        this.arr = new Object[capacity];
    }
    DynamicArray(int capacity) {
        this.capacity = capacity;
        this.arr = new Object[capacity];
    }
    public void add(Object data) {
        if (size >= capacity) {
            grow();
        }
        arr[size] = data;
        size++;
    }
    public void inset(int index,Object data) {
        if (size >= capacity) {
            grow();
        }
        for (int i=size; i>index; i--) {
            arr[i] = arr[i-1];
        }
        arr[index] = data;
        size++;
    }
    public void delete(Object data) {
        for (int i=0; i<size; i++) {
            if (arr[i] == data) {
                for (int j=0; j<(size-i-1); j++) {
                    arr[i + j] = arr[i + j + 1];
                }
                arr[size-1] = null;
                size--;
                if (size<=(int)(capacity/3)) {
                    shrink();
                }
                break;
            }
        }
    }
    public int search(Object data) {
        for (int i=0; i<size; i++) {
            if (arr[i] == data) {
                return i;
            }
        }
        return -1;
    }
    public void grow() {
        int newCapacity = (int)(capacity) *2;
        Object[] newArr = new Object[newCapacity];
        for (int i=0; i<size; i++) {
            newArr[i] = arr[i];
        }
        arr = newArr;
        capacity = newCapacity;
    }
    public void shrink() {
        int newCapacity = (int)(capacity/2) ;
        Object[] newArr = new Object[newCapacity];
        for (int i=0; i<size; i++) {
            newArr[i] = arr[i];
        }
        arr = newArr;
        capacity = newCapacity;

    }
    public boolean isEmpty() {
        return size == 0;
    }
    public String toString() {
        String str = "";
        for (int i=0; i<capacity; i++) {
            str = str + arr[i] + ", ";
        }
        if (str != "") {
            str = "[" + str.substring(0,str.length()-2) + "]";
        } else {
            System.out.println("[]");
        }
        return str;
    }
    public static void main(String[] args) {
        DynamicArray dynamicArray = new DynamicArray(3);

//        dynamicArray.add("Hello"); this four line for test the grow method
//        dynamicArray.add("World");
//        dynamicArray.add("Sunil");
//        dynamicArray.add("Mca");

        dynamicArray.add("Hello");
          dynamicArray.add("World");
          dynamicArray.add("Sunil");
//          dynamicArray.add("Mca");
//          dynamicArray.delete("Hello");
//          dynamicArray.delete("World");


      //  System.out.println(dynamicArray.search("World")); // here is the world is in index 1
       // dynamicArray.inset(1,"From");
       // dynamicArray.delete("Sunil");
        //System.out.println(dynamicArray.search( "World")); // here is the world is in index 2 coz we add from in index 1

        System.out.println(dynamicArray);
        System.out.println("size: " + dynamicArray.size);
        System.out.println("capacity: " + dynamicArray.capacity); //this line find capacity of a dynaminArray
        System.out.println("empty: " + dynamicArray.isEmpty());
    }
}
