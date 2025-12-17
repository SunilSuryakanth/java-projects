public class InterpolationSearch {
    /*
    interpolation search = improvement over binary search best used for "uniformally"
    distributed data "guesses" where a value might be based on calculated probe results if
    probe is incorrect, search area is narrowed, and a new prob is calculated

    average case: O(log(n)))
    worst case: O(n) [values increase exponentially]
     */
    public static void main(String[] args) {
        int arr[] = {1,2,4,8,16,32,64,128,256,512,1024};
        int index = interpolationSearch(arr,256);

        if (index == -1) {
            System.out.println("Item not found");
        } else {
            System.out.println("Item found at the index of: " + index);
        }
    }
    private static int interpolationSearch(int[] arr, int value) {
        int low = 0;
        int high = arr.length-1;

        while (value >= arr[low] && value <= arr[high] && low<=high ) {
            int probe = low + (high-low) *(value-arr[low])/(arr[high]-arr[low]);
            System.out.println("Probe is: " +probe ); // this is for only educational purpose

            if (arr[probe] == value) {
                return probe;
            } else if (arr[probe] < value) {
                low = probe + 1;
            } else high = probe -1;
        }
        return -1;
    }
}
