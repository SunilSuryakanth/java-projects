import java.util.Scanner;

public class BigONotation {
    /*

    O(1) = A; //constant time
    O(log n) = B; // logarithmic time
    O(n) = A; // linear time
    O(n log n) = C; // quasilinear time
    O(n^2) = D; // quadratic time
    O(n!) = E; // factorial time

     */
    public static int addBigOofN(int number) { // this run n times that takes high time O(n)
        int sum =0;
        for (int i=1; i<=number; i++) {
            sum += i;
        }
        return sum;
    }
    public static int addBigOof1(int number) { // this take 2-3 tymes that is also we call less time O(1)
        int sum = number *(number+1)/2;
        return sum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number where you go with sumOfNatural: ");
        int number = sc.nextInt();
        System.out.println(addBigOof1(number));
        System.out.println(addBigOofN(number));
    }
}
