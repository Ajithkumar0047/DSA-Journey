public long[] FindProductOfArrayExceptSelf(int n, int[] a) {
    long[] ans = new long[n];

    for (int i = 0; i < n; i++) {
        long pr = 1;

        for (int j = 0; j < n; j++) {
            if (i != j) {
                pr *= a[j];
            }
        }

        ans[i] = pr;
    }

    return ans;
}