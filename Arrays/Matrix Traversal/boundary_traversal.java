public static void printboundaryTraversal(int m, int n, int[][] mat) {
    for (int i = 0; i < n - 1; i++) {
        System.out.print(mat[0][i] + " ");
    }

    for (int i = 0; i < m - 1; i++) {
        System.out.print(mat[i][n - 1] + " ");
    }

    for (int i = n - 1; i > 0; i--) {
        System.out.print(mat[m - 1][i] + " ");
    }

    for (int i = m - 1; i > 0; i--) {
        System.out.print(mat[i][0] + " ");
    }
}