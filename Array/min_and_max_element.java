import java.util.Scanner;

public class min_and_max_element {
    public static void main(String[] args) {

        int[] arr = new int[5];
        for (int i = 0; i < arr.length; i++){
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter value for arr[" + i + "]: ");   
            arr[i] = scanner.nextInt();
        }

        int min = arr[0]; 
        int max = arr[0]; 

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        System.out.println("Minimum element: " + min);
        System.out.println("Maximum element: " + max);
    }
}
