import java.util.*;
// https://www.youtube.com/watch?v=xJ7FAPhfsZs
public class KintegerArraysfrom1toN {
    static final int MOD = 10000;

    public static int solve(int n, int prev, int k, int[][] dp) {

        if (k == 1) {
            return 1;
        }

        if (dp[prev][k]!=-1) return dp[prev][k];

        int ans = 0;

        for (int i = prev * 2; i <= n; i += prev) {
            ans = (ans + solve(n, i, k - 1, dp)) % MOD;
        }

        dp[prev][k] = ans;
        return ans;
    }

    public static int solveTab(int n, int k) {

        int[][] dp = new int[n + 1][k + 1];

        // Base case
        for (int i = 1; i <= n; i++) {
            dp[i][1] = 1;
        }

        // Build answers for lengths 2 to k
        for (int len = 2; len <= k; len++) {

            for (int prev = 1; prev <= n; prev++) {

                int ans = 0;

                for (int i = prev * 2; i <= n; i += prev) {
                    ans = (ans + dp[i][len - 1]) % MOD;
                }

                dp[prev][len] = ans;
            }
        }

        int res = 0;

        for (int i = 1; i <= n; i++) {
            res = (res + dp[i][k]) % MOD;
        }

        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        // int[][] dp =new int[n+1][k+1];

        // for (int i = dp.length - 1; i>=0; i--) {
        //     Arrays.fill(dp[i], -1);
        // }

        // int ans = 0;

        // for (int i = 1; i <= n; i++) {
        //     ans = (ans + solve(n, i, k,dp)) % MOD;
        // }

        // System.out.println(ans);

        System.out.println(solveTab(n, k));
    }
}
