import java.util.*;
public class Test {
    public static void main(String[] args) {
        int[] num = {2,5,8,3,4,6,10,15,20};
        Scanner scanner = new Scanner(System.in);

        /* Task:
         * Identify the index of a given valie
         * swap two values in an array
         * sort an array into ascending and descending order
         * linear search 
         * binary search
         */

         //Task 1
         System.out.println(" Finding the index ");
         System.out.println(Arrays.toString(num));
         System.out.print("Enter a number from the array: ");
         int first = scanner.nextInt();

         for (int i = 0; i < num.length; i++) {
            if (first==num[i]) {
                System.out.println("The index of the number you entered in this array is " + i);
            }
         }

         //Task 2
         System.out.println(" Switching two numbers ");
         int x=num[0];
         int y=num[5];
         num[0]=y;
         num[5]=x;
         System.out.println(Arrays.toString(num));

        //Task 3
        System.out.println(" Ascending & Descending Order ");
        Arrays.sort(num);
        System.out.println("Ascending order:" + Arrays.toString(num));
        
        Integer[] numDescending = {2,5,8,3,4,6,10,15,20};
        Arrays.sort(numDescending, (a,b) -> b -a);
        System.out.println("Descending order:" + Arrays.toString(numDescending));

        //Task 4
        System.out.println(" Linear Search ");
        System.out.println(Arrays.toString(num));
        System.out.println("Enter a number from thr array: ");
        int second = scanner.nextInt();
        boolean found = false;

        for (int i = 0; i < num.length; i++) {
            if (num[i] == second) {
                System.out.println(second +" found at index " + i);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("The number you entered was not found");
        }

        //Task 5
        System.out.println(" Binary Search ");
        System.out.println(Arrays.toString(num));
        System.out.println("Enter a number from thr array: ");
        int third = scanner.nextInt();

        int low = 0;
        int high = num.length -1;

        while (low<=high) {
            int mid = (low + high) / 2;

            if (num[mid] == third) {
                System.out.print(third +" found at index " + mid);
                found = true;
                break;
            } else if (num[mid] < third) {
                low = mid + 1;
            } else {
                high = mid -1;
            }
        }

        if (!found) {
            System.out.println("The number you entered was not found");
        }
         scanner.close();
    }
}