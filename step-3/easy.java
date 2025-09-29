import java.util.ArrayList;
import java.util.Arrays;

public class easy {
    public static void main(String[] args) {
        int arr[] = {2,7,11,15};
        System.out.println(Arrays.toString(twoSum(arr, 9)));
    }

    public static int largest(int arr[]) {
        int largest = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (largest < arr[i])
                largest = arr[i];
        }
        return largest;
    }

    public static int sl(int arr[]) {
        int largest = arr[0];
        int sl = arr[1];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > largest) {
                sl = largest;
                largest = arr[i];
            }
        }
        return sl;
    }

    public static boolean sorted(int arr[]) {
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                return false;
            }
        }
        return true;
    }

    // remove duplicates, order doesnt matter
    public static int removeDup(int[] arr) {
        int i = 0;
        for(int j = 1; j<arr.length; j++){
            if(arr[i]!= arr[j]){
                arr[i+1] = arr[j];
                i++;
            }
        }
        System.out.println(Arrays.toString(arr));
        return i+1;
    }


    public static void leftRotate(int arr[]){
        int fe = arr[0];
        for(int i = 0; i<arr.length-1; i++){
            arr[i] = arr[i+1];
        }
        arr[arr.length-1] = fe;
        System.out.println(Arrays.toString(arr));
    }

    public static void rotateByn(int arr[] , int n){
        reverse(arr,0,n-1);
        reverse(arr, n, arr.length-1);
        reverse(arr, 0 , arr.length-1);
        System.out.println(Arrays.toString(arr));
    }

    public static void reverse(int arr[], int start, int end){
        while(start<end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    public static void zeroesToEnd(int arr[]){
        int i = 0;
        for(int j = 0;j<arr.length; j++){
            if(arr[j]!=0){
                //swap with j
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;
            }
        }
        System.out.println(Arrays.toString(arr));
    }

    public static int linearSearch(int arr[] , int el){
        for(int i = 0; i<arr.length; i++){
            if(arr[i] == el){
                return i; //returning the index
            }
        }
        return -1;
    }

    public static void union(int arr1[] , int arr2[]){
        int i = 0;
        int j = 0;
        ArrayList<Integer> list = new ArrayList<>();
        list.add(0);
        while(i<arr1.length && j<arr2.length){
            if(arr1[i]<= arr2[j]){
                if(list.get(list.size()-1) != arr1[i]){
                    list.add(arr1[i]);
                    
                }
                i++;
            }
            else{
                if(list.get(list.size()-1) != arr2[j]){
                    list.add(arr2[j]);
                }
                j++;
            }
        }
        if(i<arr1.length){
            for(int x = i; x<arr1.length;x++){
                if(list.get(list.size()-1) != arr1[x]){
                    list.add(arr1[x]);
                }
            }
        }

        if(j<arr2.length){
            for(int x = j; x<arr2.length;x++){
                if(list.get(list.size()-1) != arr2[x]){
                    list.add(arr2[x]);
                }
            }
        }
        list.remove(0);
        System.out.println(list);
    }

    public static int[] twoSum(int arr[] , int target){

    }
}
