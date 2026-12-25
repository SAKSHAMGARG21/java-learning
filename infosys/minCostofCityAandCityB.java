import java.util.*;

// link: https://www.youtube.com/watch?v=T63J1FMRjpM
public class minCostofCityAandCityB {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[2*n];
        int[] b = new int[2*n];

        for (int i = 0; i < 2*n; i++) {
            a[i] = sc.nextInt();
        }

        for (int i = 0; i < 2*n; i++) {
            b[i] = sc.nextInt();
        }

        int costA = 0;
        int[] diff = new int[2*n];
        for (int i = 0; i < a.length; i++) {
            costA += a[i];
            int costB = Math.min(a[i], b[i]) + b[i];
            diff[i] = costB - a[i];
        }

        Arrays.sort(diff);

        for (int i = 0; i < diff.length/2; i++) {
            costA += diff[i];
        }

        System.out.println(costA);
    }
}
