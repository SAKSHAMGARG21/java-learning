import java.util.*;

public class Rec2 {
    public static int maxProduct(int n) {
        if (n == 2)
            return 1;
        if (n == 3)
            return 2;

        int ans = 1;
        while (n > 4) {
            ans *= 3;
            n -= 3;
        }
        ans *= n;

        return ans;
    }
    public static int maxProduct2(int n) {
        // if (n == 1) return 1;

        // int mx = 0;
        // for (int i = 1; i < n; i++) {
        //     int product = i * maxProduct2(n - i);
        //     mx = Math.max(mx, product);
        // }
        // return mx;

         if (n == 1) {
            return 1;
        }

        int max = 0;

        for (int i = 1; i < n; i++) {

            // Stop splitting here
            int product1 = i * (n - i);

            // Continue splitting recursively
            int product2 = i * maxProduct2(n - i);

            max = Math.max(max, Math.max(product1, product2));
        }

        return max;
    }   
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();

        // int mx = maxProduct(n);
        int mx = maxProduct2(n);
        System.out.println(mx);
    }
}
