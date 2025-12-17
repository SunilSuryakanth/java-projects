import java.util.Arrays;

public class Demo {
    public static void main(String[] args) {
        int arr[] = new int[1000];
        int target = 343;
        int index = binarySearch(arr,target);
        if (index == -1) {
            System.out.println("Item not found ");
        } else {
            System.out.println("Item found int the index: " +index );
        }
    }
    public static int binarySearch(int arr[],int target) {
        int low = 0;
        int high = arr.length-1;

        while (low <=0) {
            int middel = low + (high-low)/2;
            int value = arr[middel];

            if (value <target) low = middel + 1;
            else if (value > target) high = middel -1;
            else return middel;
        }
        return -1;
    }
}
