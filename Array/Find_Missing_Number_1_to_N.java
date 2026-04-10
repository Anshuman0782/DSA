import java.util.Scanner;
public class Find_Missing_Number_1_to_N {
    public static void main(String[] args) {

        int[] arr = new int[5];
        for(int i = 0; i < arr.length; i++) {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter value for arr[" + i + "]: ");
            arr[i] = scanner.nextInt();
        }

        int n = arr.length + 1; 

        int totalSum = n * (n + 1) / 2;

        int arraySum = 0;

        for(int i = 0; i < arr.length; i++) {
            arraySum += arr[i];
        }

        int missing = totalSum - arraySum;

        System.out.println("Missing number = " + missing);
    }
}