package arrays;
//Question: Find the largest and smallest element of an array.
import java.util.Scanner;
public class maxelement_array {
    public static void main(String[] args) {
         System.out.println("Enter the number of elements: ");
    Scanner sc=new Scanner(System.in);
     int a=sc.nextInt();
     System.out.println("Enter the numbers: ");
     int [] arr= new int[a];
     for(int i=0; i<a; i++){
        arr[i]=sc.nextInt();
     }
     int max=arr[0];
     int min=arr[0];
     for(int i=0; i<a; i++){
        if(arr[i]>max){max=arr[i];}
     }
     for(int i=0; i<a; i++){
        if(arr[i]<min){min=arr[i];}
     }
    System.out.println("Maximum element is: "+max+" & Minimum element is: "+min);
    }
}
