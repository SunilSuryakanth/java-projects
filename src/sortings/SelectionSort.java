package sortings;

public class SelectionSort {
    public static void main(String[] args) {
        selectionSort();
    }
    private static void selectionSort() {
        int arr[] = {3,8,5,4,7,9,2,1,6};
        for (int i=0; i<arr.length-1; i++) {
            int min = i;
            for (int j=i+1; j<arr.length; j++) {
                if (arr[min] > arr[j]) {
                   min = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[min];
            arr[min] = temp;
        }
        for (int i: arr) {
            System.out.print(i + " ");
        }
    }
}
