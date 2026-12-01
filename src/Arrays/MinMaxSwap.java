package Arrays;
import java.util.*;
public class MinMaxSwap {
    public static int[] minmaxSwap(int[] arr){
        int n = arr.length;
        int min = arr[0];
        int max = arr[0];

        int minIndex = 0;
        int maxIndex = 0;

        for(int i = 0 ; i < n ; i ++){
            if(arr[i] < min){
                min = arr[i];
                minIndex = i;
            }
            else{
                max = arr[i];
                maxIndex = i;
            }
        }

        int temp = arr[minIndex];
        arr[minIndex] = arr[maxIndex];
        arr[maxIndex] = temp;

        return arr;
    }

    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value for n");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.print("Enter n elements to perform method");

        for(int i = 0 ; i < n ; i ++){
            arr[i] = sc.nextInt();
        }
        int[] result = minmaxSwap(arr);
        System.out.print(Arrays.toString(result));
        sc.close();
    }
}
