import java.util.Scanner;
public class Sum_and_Average_of_Array {
    public static void main(String[] args) {
        int[] arr = new int[5];
        for (int i =0; i < arr.length; i++){
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter value for arr[" + i + "]: ");   
            arr[i] = scanner.nextInt();
        }
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        double average = (double) sum / arr.length;
        System.out.println("Sum of array: " + sum);
        System.out.println("Average of array: " + average);
    }
}
