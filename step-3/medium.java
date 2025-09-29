import java.util.*;
import java.util.HashMap;

public class medium {
    public static void main(String[] args) {
        int arr[] = {7,1,5,3,6,4};
        System.out.println(leaders(arr));
    }
    public static int[] twoSum(int arr[] , int target){
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i = 0; i<arr.length; i++){
            if(map.containsKey(target-arr[i])){
                return new int[] {map.get(target-arr[i]) , i};
            }
            else{
                map.put(arr[i], i);
            }
        }

        return new int[] { -1, -1};
    }

    public static int majorityElement(int arr[]){
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i = 0; i<arr.length; i++){
            map.put(arr[i], map.getOrDefault(arr[i], 0)+ 1);
            if(map.get(arr[i]) > arr.length/2){
                return arr[i];
            }
        }

        return -1;
    }

    public static int buySellStock(int arr[]){
        int l = 0;
        int r = 1;
        int maxProfit = 0;
        while(l<arr.length && r<arr.length){
            if(arr[l]>arr[r]){
                l=r;
            }
            else if(arr[r]-arr[l] > maxProfit){
                maxProfit = arr[r] - arr[l];
            }
            r++;
        }
        return maxProfit;
    }

    public static ArrayList<Integer> leaders(int arr[]){
        int leader = arr[arr.length-1];
        ArrayList<Integer> ans = new ArrayList<>();
        for(int i = arr.length-1; i>=0; i--){
            if(arr[i]>=leader){
                leader = arr[i];
                ans.add(leader);
            }
        }
        return ans;
    }
}
