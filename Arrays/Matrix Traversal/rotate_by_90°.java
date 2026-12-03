public void rotateMatrixBy90(int[][] mat, int row, int col) {

    // Step 1: Transpose the matrix
    for (int i = 0; i < row; i++) {
        for (int j = i + 1; j < col; j++) {
            int temp = mat[i][j];
            mat[i][j] = mat[j][i];
            mat[j][i] = temp;
        }
    }

    // Step 2: Reverse each row
    for (int i = 0; i < row; i++) {
        for (int j = 0; j < col / 2; j++) {
            int temp = mat[i][j];
            mat[i][j] = mat[i][col - 1 - j];
            mat[i][col - 1 - j] = temp;
        }
    }
}
