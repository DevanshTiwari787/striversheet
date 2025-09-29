class Solution {
    public static void main(String[] args) {
        int mat[][] = {{0,0}, {0, 0}};
        System.out.println(rowWithMax1s(mat));
    }
    public static int rowWithMax1s(int[][] mat) {
       int max = -1;
        int maxRow = Integer.MIN_VALUE;
        for(int i =0; i<mat.length; i++){
            int ones = findCount(mat[i]);
            if(max<ones){
                maxRow = i;
                max = ones;
            }
        }
        if(max <= 0) return -1;
        return maxRow;
    }
    public static int findCount(int matrix[]){
        int start = 0;
        int end = matrix.length-1;
        while(start<=end){
            int mid = start + (end-start)/2;
            if(matrix[mid]==1){
                end = mid-1;
            }
            else{
                start = mid+1;
            }
        }
        return matrix.length-start;
    }
}