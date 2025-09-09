//Question: create a array and store next greatest elements in a new array.
//          example-   a={21, 32, 54, 25, 10}  ,  b={54, 54, 25, 10, -1}
//          explain-   21,next->[32, "54", 25, 10] , greatest->54 ~ Replacing 21->54  
package arrays;

public class nextGreatestElement {
 public static void main(String[] args) {
   int[] arr = {21, 32, 54, 25, 10, 30};
   int n = arr.length;
   int[] ans = new int[n];
    ans[n-1]=-1;                //ans[n-1] = -1
   int nge = arr[n-1];
   for(int i=n-2; i>=0; i--){
    ans[i]=nge;                 //ans[n-2] = arr[n-1]-> prothom nge
    nge=Math.max(nge, arr[i]);  //nge er notun value holo purono nge ar arr[n-2] er modhye jeta boro
   }
   for(int ele:ans){
    System.out.print(ele+" ");
   }
 }   
}
 