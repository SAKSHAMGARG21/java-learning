package code;

import code.others.tools.Calc;
import code.others.tools.AdvCalc;
import java.util.ArrayList;

public class Demo {

    public static void main(String[] args) {
        System.out.println("hello");
        Calc object = new Calc();
        AdvCalc object1 = new AdvCalc();
        ArrayList obj = new ArrayList();

        System.out.println(object1.mul(5, 6));
        // System.out.println("Enter a number: ");
        // Scanner sc = new Scanner(System.in);
        // int n = sc.nextInt();

        // int rev = 0;
        // while (n != 0) {
        // int rem = n % 10;
        // rev = (rev * 10) + rem;
        // n /= 10;
        // }

        // n = rev;

        // int i = 0;
        // int sum = 0;
        // while (n != 0 && i <= 3) {

        // if (i == 0 || i == 3) {
        // sum += n % 10;
        // }
        // i++;
        // n /= 10;
        // }

        // System.out.println(sum);
    }
}
