import java.util.*;

public class l001{

    public static Scanner sc = new Scanner(System.in);

    public static void display2(int[] arr){     //get
        for(int ele:arr){
            System.out.println(ele);               
        }
    }

    public static void display(int[] arr){      //get
        for(int i=0 ; i<arr.length ; i++){
            System.out.println(arr[i]);
        }
    }

    public static void input(int[] arr){        //set
        int n = arr.length;
        for(int i=0 ; i<n ; i++){
            arr[i] = sc.nextInt();
        }
    }


    public static void main(String[] args){

        int n = sc.nextInt();
        
        int[] arr = new int[n];

        // System.out.println("output: "+n);
        input(arr);
        // display(arr);
        display2(arr);

    }
}
 