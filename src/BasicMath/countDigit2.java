package BasicMath;
import java.util.*;
public class countDigit2 {
    public static int countOddDigit(int n){
        long num = Math.abs((long) n);

        if(num == 0){
            return 0;
        }

        int count = 0;

        while(num > 0){
            int digit = (int) (num % 10);

            if(digit % 2 != 0){
                count ++;
            }
            num /= 10;
        }

        return count;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int ans = countOddDigit(n);

        System.out.print(ans);
        System.out.print(ans);//

        //sc.close();
        //sc.close();


        //sc.close();
        //sc.close();
        //sc.close();
        //sc.close();
        //sc.close();
        //sc.close();
        //sc.close();
        //sc.close();
        //sc.close();
        //sc.close();
        //sc.close();
        //sc.close();
        //sc.close();

        sc.close();
    }
}
