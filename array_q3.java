package arrays;
//Question: Take a integer input from user and find if the element is present in the array or not.
import java.util.Scanner;
public class array_q3 {
  public static void main(String[] args) {

    System.out.println("Enter a integer number: ");
    Scanner sc=new Scanner(System.in);
    int a=sc.nextInt();
    int [] arr= {23, 22, 40, 35, 33, 1, 2, 3, 10, 7, 5};

    boolean b = false;
    for(int i=0; i<arr.length; i++){
        if(a==arr[i]){
            b=true;
            break;
        } 
    }
    if(b==true){
        System.out.println("Element found");
}else{System.out.println("Elemnt not found");}
}
}
