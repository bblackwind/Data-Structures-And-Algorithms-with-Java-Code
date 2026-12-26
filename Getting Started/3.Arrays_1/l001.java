import java.util.*;

public class l001{

    public static Scanner sc = new Scanner(System.in);

    public static void display2(int[] arr){     //get
        for(int ele:arr){
            System.out.println(ele);               
        }
    }

    public static void display1(int[] arr){      //get
        for(int i=0 ; i<arr.length ; i++){
            System.out.println(arr[i]);
        }
    }

    public static void input1(int[] arr){        //set
        int n = arr.length;
        for(int i=0 ; i<n ; i++){
            arr[i] = sc.nextInt();
        }
    }

    public static int[] input2(int n){        //set
        int[] arr = new int[n];
        for(int i=0 ; i<arr.length ; i++){
            arr[i] = sc.nextInt();
        }
        return arr;
    }

    public static int maximum(int[] arr){
        int maxEle = -(int)1e9;
        for(int i=0 ; i<arr.length ; i++){
            if(arr[i] > maxEle){
                maxEle = arr[i];
            }
        }
        return maxEle;
    }

    public static int minimum(int[] arr){
        int minEle = (int)1e9;
        for(int i=0 ; i<arr.length ; i++){
            if(arr[i] < minEle){
                minEle = arr[i];
            }
        }
        return minEle;
    }

    public static int find(int[] arr, int data){
        for(int i=0 ; i<arr.length ; i++){
            if(data == arr[i]){
                return i;
            }
        }
        return -1;
    }

    public static int spanOfArray(int[] arr){
        int max = maximum(arr);
        int min = minimum(arr);
        return (max-min);
    }

    public static void swap(int[] arr, int i, int j){  
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;  
    }

    public static void reverseOfArray(int[] arr){
        int i=0;
        int j = arr.length - 1;
        while(i<j){
            swap(arr,i,j);
            i++;
            j--;
        }
    }


    public static void main(String[] args){

        int n = sc.nextInt();      
        // int[] arr = new int[n];
        // System.out.println("output: "+n);
        // input1(arr);
        int[] arr = input2(n);
        // display1(arr);
        // display2(arr);
        // System.out.println(maximum(arr));
        // System.out.println(minimum(arr));
        // System.out.println(find(arr,-3));
        // System.out.println(spanOfArray(arr));
       reverseOfArray(arr);
       display1(arr);

    }

    
}
 