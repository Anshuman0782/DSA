import java.util.Scanner;
public class Move_All_Zeros_to_End {
    public static void main(String[] args) {

        int[] arr = new int[5];
        for(int i = 0; i < arr.length; i++) {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter value for arr[" + i + "]: ");
            arr[i] = scanner.nextInt();
        }


        int index = 0; // position to place non-zero elements

        // Step 1: Move all non-zero elements forward
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] != 0) {
                arr[index] = arr[i];
                index++;
            }
        }

        // Step 2: Fill remaining positions with 0
        while(index < arr.length) {
            arr[index] = 0;
            index++;
        }

        // Print result
        for(int num : arr) {
            System.out.print(num + " ");
        }
    }
}