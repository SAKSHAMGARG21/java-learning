import java.util.*;
// https://www.youtube.com/watch?v=xJ7FAPhfsZs
public class minStacks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int h = sc.nextInt();

        Arrays.sort(a);
        Map<Integer, Integer> map = new LinkedHashMap<>();

        int zero =0;
        for (int i = n-1; i >= 0; i--) {
            if (a[i] == 0){
                zero++;
            }else{
                map.put(a[i], map.getOrDefault(a[i], 0) + 1);
            }
        }

        long stk = 0;
        long freeslot =0;
        for (int key : map.keySet()) {
            int count = map.get(key);
            stk += count / h;
            if (count % h > 0 ){
                stk++;
                freeslot += (h - count % h);
            }
        }

        long lastover = Math.max(0,zero - freeslot);
        if (lastover > 0){
            stk += (lastover + h - 1) / h;
        }
        System.out.println(stk);
    }
}
