import java.util.Arrays;
import java.util.Scanner;
public class concatinationOfArray {
  public static void main(String[] args) {
    System.out.println("Enter the size of the array:");
    try (Scanner input = new Scanner(System.in)) {
      int n = input.nextInt();
      int[] arr = new int[n];
      System.out.println("Enter the elements of the array");
      int[] ansarr = new int[2*n];
      for (int i = 0; i < arr.length; i++) {
        arr[i]= input.nextInt();
        ansarr[i]= arr[i];
        ansarr[i+n]= arr[i];
      }
      System.out.println(Arrays.toString(ansarr));
    }

  }
}
