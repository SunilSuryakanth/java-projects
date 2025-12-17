package educationalPurpose;
import java.util.Scanner;

public class TestSorts {
    public static void main(String[] args) {
        bubbleSort();
        selectionSort();
        insertionSort();
        Scanner sc = new Scanner(System.in);
        int i,size;
        System.out.print("\nEnter the Merge sort's size: ");
        size = sc.nextInt();
        int arr[] = new int[size];
        System.out.print("Now, enter the " + size + " elements which you want in MergeSort: ");
        for (i =0; i<size; i++) {
            arr[i] = sc.nextInt();
        }
        merge(arr);
        for (int a: arr) {
            System.out.print(a + " ");
        }
    }
    public static void bubbleSort() {
        Scanner sc = new Scanner(System.in);
        int i,temp,j,size;
        System.out.print("Enter the bubble sort's size: ");
        size = sc.nextInt();
        int arr[] = new int[size];
        System.out.print("Now, enter the " + size + " elements which you want in bubbleSort: ");
        for (i =0; i<size; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("Here printing in bubbleSort form: ");
        for (i=0; i<arr.length-1; i++) {
            for (j=0; j<arr.length-i-1; j++) {
                if (arr[j] > arr[j+1]) {
                    temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        for (int a: arr)  System.out.print(a + " ");
    }
    public static void selectionSort() {
        Scanner sc = new Scanner(System.in);
        int i,min,j,temp,size;
        System.out.print("\nEnter the Selection sort's size: ");
        size = sc.nextInt();
        int arr[] = new int[size];
        System.out.print("Now, enter the " + size + " elements which you want in SelectionSort: ");
        for (i =0; i<size; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Here is the array in selectionSort form: ");
        for (i=0; i<arr.length-1; i++) {
            min = i;
            for (j=i+1; j<arr.length; j++) {
                if (arr[min] > arr[j]) {
                    min = j;
                }
            }
            temp = arr[i];
            arr[i] = arr[min];
            arr[min] = temp;
        }
        for (int a: arr) System.out.print(a + " ");
    }
    public static void insertionSort() {
        Scanner sc = new Scanner(System.in);
        int i,j,temp,size;
        System.out.print("\nEnter the Insertion sort's size: ");
        size = sc.nextInt();
        int arr[] = new int[size];
        System.out.print("Now, enter the " + size + " elements which you want in InsertionSort: ");
        for (i =0; i<size; i++) {
            arr[i] = sc.nextInt();
        }
        for (i=1; i< arr.length; i++) {
            temp = arr[i];
            j = i-1;
            while (j>=0 && arr[j] > temp) {
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = temp;
        }
        for (int a: arr) System.out.print(a + " ");
    }
    public static void merge(int arr[]) {
        int length= arr.length;
        if (length == 1) return; // base case

        int middle = length/2;
        int leftArr[] = new int[middle];
        int rightArr[] = new int[length-middle];

        int i=0,j=0;
        for (; i<arr.length; i++) {
            if (i < middle) {
                leftArr[i] = arr[i];
            }else {
                rightArr[j++] = arr[i];
            }
        }
        merge(leftArr);
        merge(rightArr);
        mergeSort(leftArr,rightArr,arr);
    }
    public static void mergeSort(int leftArr[], int rightArr[], int arr[]) {
        int leftSize = arr.length/2;
        int rightSize = arr.length-leftSize;
        int i=0,l=0,r=0;
        while (l<leftSize && r<rightSize) {
            if (leftArr[l] < rightArr[r]) {
                arr[i++] = leftArr[l++];
            } else {
                arr[i++] = rightArr[r++];
            }
        }
        while (l<leftSize) {
            arr[i++] = leftArr[l++];
        }
        while (r<rightSize) {
            arr[i++] = rightArr[r++];
        }
    }
}
