
class highspring {
    public static void main(String[] args) {
        // int[] arr = {1, 1, 2, 2, 3, 4, 4, 8, 8};
        // int[] arr = {2, 1, 4, 7, 3, 2, 5};
        int[] arr = { 4, 5, 6, 7, 3, 2, 1 };
        int n = arr.length;
        // int s = 0;
        // int h = n - 1;
        // while(s < h){
        // int mid = s + (h - s)/ 2;
        // if (mid % 2 == 1){
        // mid--;
        // }

        // if (arr[mid] == arr[mid + 1]){
        // s = mid + 2;
        // } else {
        // h = mid;
        // }
        // }
        // System.out.println(arr[s]);

        // int mx = Integer.MIN_VALUE;
        // int ans =-1;
        // for(int i=0;i<n;i++){
        // if (mx < arr[i]){
        // mx = arr[i];
        // ans = i;
        // }
        // }

        int s = 0;
        int e = n - 1;
        while (s < e) {
            int mid = s + (e - s) / 2;
            if (arr[mid] < arr[mid + 1]) {
                s = mid + 1;
            } else {
                e = mid;
            }
        }
        System.out.println(arr[s]);
    }
}