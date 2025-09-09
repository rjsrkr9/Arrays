package arrays;
//Question: Sum of all elements of the array.
import java.util.Scanner;
public class sumOfArray {
public static void main(String[] args) {
    System.out.println("Enter the number of elements: ");
    Scanner sc= new Scanner(System.in);
    int a=sc.nextInt();
    int [] arr= new int[a];
    System.out.println("Enter the elements of the array: ");       // TAKING INPUT(ELEMENTS OF THE ARRAY)FROM USERS
    for(int i=0; i<a; i++){
        arr[i]= sc.nextInt();
    }
    int sum=0;
     for(int i=0; i<a; i++){      // CALCULATING THE SUM
        sum=sum+arr[i];
     }
 System.out.println("The sum of all elements of the array is: "+ sum);     // PRINTING THE SUM
}    
}
