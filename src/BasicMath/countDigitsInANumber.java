package BasicMath;
import java.util.*;
public class countDigitsInANumber {
    public static int countDigit(int n){
        long num = Math.abs((long)n);

        if(num == 0){
            return 1;
        }
        int count = 0 ;

        while(num > 0){
            num /= 10;
            count ++;
        }
        return count;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int ans = countDigit(n);

        System.out.print(ans);

        sc.close();
    }
}
