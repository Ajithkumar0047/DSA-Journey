class Solution {
    public ArrayList<Integer> querySum(int[] arr, int[][] queries) {
        // cod here
        ArrayList<Integer> a =new ArrayList<>();
        for(int i=0;i< queries.length;i++){
            int l = queries[i][0] -1;
            int r = queries[i][1] -1;
            int sum = 0;
            for(int j=l;j<=r;j++){
                sum += arr[j];
            }
            a.add(sum);
        }
        return a;
    }
}