import java.util.Scanner;

public class Initialize {
    public static void main(String[] args) {

       // 1 st way to initialize an array
        
        int[] arr = {10, 20, 30, 40, 50};

       
        // 2nd way to initialize an array

        int[] arr2 = new int[5];

        arr2[0] = 5;
        arr2[1] = 10;
        arr2[2] = 15;
        arr2[3] = 20;
        arr2[4] = 25;

        // 3rd way to initialize an array using user input
        
        int[] arr3 = new int[5];
        for (int i = 0; i < arr3.length; i++) {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter value for arr3[" + i + "]: ");
            arr3[i] = scanner.nextInt();
        }
        
        System.out.println("Array 1:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        System.out.println("Array 2:");
        for (int i = 0; i < arr2.length; i++) {
            System.out.print(arr2[i] + " ");
        }
        System.out.println();

        System.out.println("Array 3:");
        for (int i = 0; i < arr3.length; i++) {
            System.out.print(arr3[i] + " ");
        }
    }
}