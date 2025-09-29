import java.util.*;

public class easy {
    public static void main(String[] args) {
        int arr[] = {0,1,1,1,1,1,1,1,1,5,3,15,16,50}; //(1-50) 
        //-1
        int freq[] = new int[51];
        for(int i =0; i<arr.length; i++){
            freq[arr[i]]++;
        }

        // 1 1 1 1 1 ----(26 number of ones)
        // 0 0 0 1 1 ----(26number of terms)
        //'a' - 'a' = 0 (char)(i + 'a') 
        //'z' - a = 25 
        /*
         * 
         *  s = "abcd", t = "abcde"
         * freq = {1,1,1,1,1 0, 0 , 0 , 0-------26th el = 0}
         *       - 1 1 1 1 0
         * freq = {0,0,0,0,1 , 0 0 0 0 0 }
         */
        System.out.println(Arrays.toString(freq));
    }

    
}
