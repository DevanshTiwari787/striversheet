public class medium {
    public static void main(String[] args) {
        int matrix[][] = {{1,1,1}, {0,0,1}, {0,0,0}};
    }
    public static int nthRoot(int num, int root){
        if(num<=1){
            return num;
        }
        int start = 2;
        int end = num;
        while(start<=end){
            int mid = start + (end-start)/2;
            double val = Math.pow(mid,root);
            if((int)val == num){
                return mid;
            }
            else if((int) val > num){
                end = mid-1;
            }
            else{
                start = mid+1;
            }
        }
        return -1;
    }

    public static int maxOnes(int matrix[][]){
        int max = Integer.MIN_VALUE;
        for(int i = 0; i<matrix.length; i++){
            int ones = findOnes(matrix[i]);
            if(ones>max) max = ones;
        }
        return max;
    }

    public static int findOnes(int matrix[]){
        
    }
}
