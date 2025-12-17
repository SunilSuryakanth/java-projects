package sortings;

public class QuickSort {
        public static void main(String[] args) {
            int[] array = {9, 4, 6, 2, 7, 5, 8, 1, 3};

            quickSort(array, 0, array.length - 1);

            System.out.println("Sorted array:");
            for(int i : array) {
                System.out.print(i + " ");
            }
        }
        public static void quickSort(int[] array, int start, int end) {
            if(end <= start) return; // base case
            int pivot = partition(array, start, end);

            quickSort(array, start, pivot - 1);
            quickSort(array, pivot + 1, end);
        }
        private static int partition(int[] array, int start, int end) {
            int pivot = array[end];
            int i = start - 1;

            for(int j = start; j < end; j++) {

                if(array[j] < pivot) {
                    i++;
                    // swap(array[i], array[j])
                    int temp = array[i];
                    array[i] = array[j];
                    array[j] = temp;
                }
            }
            // swap pivot with element at i+1
            i++;
            int temp = array[i];
            array[i] = array[end];
            array[end] = temp;

            return i;  // pivot index
        }
    }

