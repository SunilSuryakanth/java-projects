package sortings;

public class MergeSort {
        /*
        merge sort recursively divide array in 2, sort, re-combine
        run- time complexity = O(n Log n)
        // space complexity = O(n)
         */
    public static void main(String[] args) {
            int arr[] = {8, 6, 3, 5, 7, 9, 0, 1, 2, 4};
            mergeSort(arr);
            for (int i=0; i<arr.length; i++) {
                System.out.print(arr[i] + " ");
            }
        }
    public static void mergeSort(int arr[]) {
        int length = arr.length;
        if (length == 1) return;

        int middle = length/2;
        int leftArr[] = new int[middle];
        int rightArr[] = new int[length-middle];

        // now inputting elements in arr[i]
        int i=0,j=0;
        for (; i<arr.length; i++) {
            if (i<middle ) {
                leftArr[i] = arr[i];
            } else {
                rightArr[j++] = arr[i];
            }
        }
        mergeSort(leftArr);
        mergeSort(rightArr);
        merge(leftArr,rightArr,arr);
    }
    public static void merge(int leftArr[], int rightArr[], int arr[]) {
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
