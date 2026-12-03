public int[][] printTransposeMatrix(int[][] mat, int n) {
    int[][] arr = new int[n][n];

    for (int i = 0; i < n; i++) {
        for (int j = 0; j < n; j++) {
            arr[i][j] = mat[j][i];
        }
    }

    return arr;
}