import java.util.*;
// https://www.youtube.com/watch?v=xJ7FAPhfsZs
public class killMonsters {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int e = sc.nextInt();
        int[] pow = new int[n];
        int[] bow = new int[n];
        for (int i = 0; i < pow.length; i++) {
            pow[i] = sc.nextInt();
        }
        for (int i = 0; i < bow.length; i++) {
            bow[i] = sc.nextInt();
        }

        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < bow.length; i++) {
            map.put(pow[i], bow[i]);
        }
        Arrays.sort(pow);
        int i=0;
        for (i = 0; i < pow.length; i++) {
            if (e < pow[i]) break;
            e += map.get(pow[i]);
        }
        System.out.println(i);
    }
}
