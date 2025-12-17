package educationalPurpose;

public class YtPrograms {
        // function to merge two subarrays
        public static void merge(int arr[], int left, int mid, int right) {
            int n1 = mid - left + 1;   // size of left subarray
            int n2 = right - mid;      // size of right subarray

            int L[] = new int[n1];
            int R[] = new int[n2];

            // copy elements to left array
            for (int i = 0; i < n1; i++) {
                L[i] = arr[left + i];
            }

            // copy elements to right array
            for (int j = 0; j < n2; j++) {
                R[j] = arr[mid + 1 + j];
            }

            int i = 0, j = 0;       // indexes for L and R
            int k = left;           // index for merged array

            // merge the two sorted subarrays
            while (i < n1 && j < n2) {
                if (L[i] <= R[j]) {
                    arr[k] = L[i];
                    i++;
                } else {
                    arr[k] = R[j];
                    j++;
                }
                k++;
            }
            // copy remaining elements of L[]
            while (i < n1) {
                arr[k] = L[i];
                i++;
                k++;
            }
            // copy remaining elements of R[]
            while (j < n2) {
                arr[k] = R[j];
                j++;
                k++;
            }
        }
        // merge sort function
        public static void mergeSort(int arr[], int left, int right) {
            if (left < right) {
                int mid = (left + right) / 2;
                mergeSort(arr, left, mid);      // left part
                mergeSort(arr, mid + 1, right); // right part

                merge(arr, left, mid, right);   // merge step
            }
        }
        public static void main(String[] args) {
            int arr[] = {38, 27, 43, 3, 9, 82, 10};

            mergeSort(arr, 0, arr.length - 1);

            System.out.println("Sorted Array:");
            for (int x : arr) {
                System.out.print(x + " ");
            }
        }
    }
