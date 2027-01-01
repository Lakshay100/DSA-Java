import java.util.Scanner;

public class arrInitialize{
    public static void main(String[] arg){
        int arr[] = {1,2,3,4,4,5,}; // here, it is a predefined array. 
        System.out.println(arr[1]); // we are accessing array elements by  particular index.


        int[] arr1 = new int[5]; // making a empty array of size 5
        
        Scanner sc = new Scanner(System.in);
        int i;

        System.out.println("enter the elements ");
         
        for(i=0; i < arr1.length; i++){
            arr1[i] = sc.nextInt();  // taking elements of array as input.
        }

        System.out.println("elements are");

        for(i = 0; i < arr1.length; i++ ){
            System.out.println(arr1[i]);  // traversing the array
        }

        sc.close();
    }

}