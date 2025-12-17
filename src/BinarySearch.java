import java.util.Arrays;

public class BinarySearch {
    /*
    binary search is the search algorithm that find the position
    of a target value within a sorted array
    half of the array is
     */
    public static void main(String[] args) {
        int arr[] = new int[1000000];
        int target = 554344;
        for (int i=0; i<arr.length; i++) {
            arr[i] = i;
        }
        int index2 = Arrays.binarySearch(arr,target); //this is take 0(n)
        int index = binarySearch(arr,target);

        if (index == -1) {
            System.out.println(" Item not found");
        } else System.out.println("Item found in the index of: " + index);

        if (index2 == -1) {
            System.out.println(target + " not found");
        } else System.out.println("Item found in the index2 of: " + index2);
    }
    private static int binarySearch(int arr[], int target) {
        int low = 0;
        int high = arr.length-1;
        while (low <= high) {
            int middel = low + (high-low)/2;
            int value = arr[middel];
          //  System.out.println("Middel " + value); // this only for how many took to find the number

            if (value < target) low = middel + 1;
            else if (value > target) high = middel - 1;
            else return middel; // target found
        }
        return -1; // target not found
    }
}
