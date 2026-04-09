import java.util.Scanner;
public class Check_if_Two_Arrays_Are_Equal {
    public static void main(String[] args) {
        int[] arr1 = new int[5];
        int[] arr2 = new int[5];

        for(int i = 0; i < arr1.length; i++) {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter value for arr1[" + i + "]: ");
            arr1[i] = scanner.nextInt();
        }
        for(int i = 0; i < arr2.length; i++) {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter value for arr2[" + i + "]: ");
            arr2[i] = scanner.nextInt();
        }

        boolean areEqual = true;

        if (arr1.length != arr2.length) {
            areEqual = false;
        } else {
            for (int i = 0; i < arr1.length; i++) {
                if (arr1[i] != arr2[i]) {
                    areEqual = false;
                    break;
                }
            }
        }

        if (areEqual) {
            System.out.println("The two arrays are equal.");
        } else {
            System.out.println("The two arrays are not equal.");
        }
    }
}