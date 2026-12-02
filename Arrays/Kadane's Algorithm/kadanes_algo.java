public long FindmaxSubarraySum(int a[], int n) {
    long m = Long.MIN_VALUE;
    long current = 0;

    for (int i = 0; i < n; i++) {
        current += a[i];
        m = Math.max(m, current);

        if (current < 0) {
            current = 0;
        }
    }

    return m;
}