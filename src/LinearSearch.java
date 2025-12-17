public class LinearSearch {
    // linearSearch = Iterate Through a collection one element at a time
    // this is so help full for small and midium data search in dsa
    public static void main(String[] args) {
        int arr[] = {1,53,4,6,64,7,8,5,3,6,0};
        int index =linearSearch(arr,66);
        if (index != -1) {
            System.out.println("Item found at a index of: " + index );
        } else {
            System.out.println("Item not found");
        }
    }
    private static int linearSearch(int arr[],int value) {
        for (int i=0; i<arr.length; i++) {
            if (arr[i] == value) {
                return i;
            }
        }
        return -1;
    }
}

