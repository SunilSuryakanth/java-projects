package sortings;

public class InsertionSort {
    /*
    insertion sort = after comparing element to the left
                     shift element to the right to make to insert the value

                     quadratic time complexity take here O(n^2)
                     small data set = decent
                     large data set = bad;

                     less steps then bubble sort
                     best case in O(n) compared to selection sortO(n^2)
     */
    public static void main(String[] args) {
        insertionSort();
    }
    public static void insertionSort() {
        int arr[] = {13, 5, 8, 1, 9, 2, 7, 4, 6};
        for (int i=1; i<arr.length; i++) {
            int temp = arr[i];
            int j = i-1;

            while (j >= 0 && arr[j] > temp) {
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = temp;
        }
        for (int i=0; i< arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
