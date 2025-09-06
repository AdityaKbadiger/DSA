
import java.util.Arrays;
import java.util.Scanner;
public class kidsWithCandies {
  public static void main(String[] args) {
    System.out.println("Hello World");

    @SuppressWarnings("resource")
    Scanner input = new Scanner(System.in);
 
    System.out.println("Enter the number of children:");
    int n = input.nextInt();
    int[] arr = new int[n];
    System.out.println("Enter the number of extracandies:");
    int extraCandies = input.nextInt();
    boolean[] ansarr = new boolean[n];
    ansarr[0]= true;
    System.out.println("Enter the candies of each child:");
      for (int i = 0; i < n; i++) {
        arr[i]= input.nextInt();
        arr[i] = arr[i] +extraCandies;
      }     
      for (int i = 1; i < ansarr.length; i++) {
        if (arr[i]>arr[i-1]) {
          ansarr[i]= true;
        }
        else{
          ansarr[i]= false;
        }
      }
    
      System.out.println(Arrays.toString(ansarr));
  }
}