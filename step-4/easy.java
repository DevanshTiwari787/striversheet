import java.util.Arrays;

public class easy {
    public static void main(String[] args) {
        int arr[] = { 4,5,6,7,1,2,3 };
        System.out.println(totalRotations(arr));
    }

    public static int binarySearch(int arr[], int key) {
        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] == key) {
                return mid;
            } else if (arr[mid] > key) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }

        return -1;
    }

    /*
     * Example 1:
     * Input Format: N = 4, arr[] = {1,2,2,3}, x = 2
     * Result: 1
     * Explanation: Index 1 is the smallest index such that arr[1] >= x.
     * 
     * Example 2:
     * Input Format: N = 5, arr[] = {3,5,8,15,19}, x = 9
     * Result: 3
     * Explanation: Index 3 is the smallest index such that arr[3] >= x.
     * 
     */
    public static int lowerBound(int arr[], int key) {
        int start = 0;
        int end = arr.length - 1;
        int ans = arr.length; // default: not found, would be end+1

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (arr[mid] >= key) {
                ans = mid; // possible answer
                end = mid - 1; // move left to find smaller index
            } else {
                start = mid + 1; // move right
            }
        }
        return ans; // if not found, returns arr.length
    }

    /*
     * smallest index such that arr[index]>key
     * upper bound
     * Example 1:
     * Input Format: N = 4, arr[] = {1,2,2,3}, x = 2
     * Result: 3
     * Explanation: Index 3 is the smallest index such that arr[3] > x.
     * 
     * Example 2:
     * Input Format: N = 6, arr[] = {3,5,8,9,15,19}, x = 9
     * Result: 4
     * Explanation: Index 4 is the smallest index such that arr[4] > x.
     * 
     */

    public static int upperBound(int arr[], int key) {
        int s = 0;
        int e = arr.length - 1;
        int ans = arr.length;
        while (s <= e) {
            int mid = s + (e - s) / 2;
            if (arr[mid] == key || arr[mid] < key) {
                s = mid + 1;
            } else if (arr[mid] > key) {
                ans = mid;
                e = mid - 1;
            }
        }

        return ans;
    }

    public static int ceil(int arr[], int key) {
        int s = 0;
        int e = arr.length - 1;
        int ans = Integer.MAX_VALUE;

        while (s <= e) {
            int m = s + (e - s) / 2;
            if (arr[m] == key) {
                return arr[m];
            } else if (arr[m] > key) {
                ans = arr[m];
                e = m - 1;
            } else {
                s = m + 1;
            }
        }
        return ans;
    }

    public static int floor(int arr[], int key) {
        int s = 0;
        int e = arr.length - 1;
        int ans = Integer.MAX_VALUE;
        while (s <= e) {
            int m = s + (e - s) / 2;
            if (arr[m] == key) {
                return arr[m];
            } else if (arr[m] > key) {
                e = m - 1;
            } else {
                ans = arr[m];
                s = m + 1;
            }
        }
        return ans;
    }

    public static int[] ceilAndFloor(int arr[], int key) {
        int s = 0, e = arr.length - 1;
        int ceil = Integer.MAX_VALUE;
        int floor = Integer.MIN_VALUE;

        while (s <= e) {
            int m = s + (e - s) / 2;

            if (arr[m] == key) {
                return new int[] { arr[m], arr[m] }; // both ceil & floor are key
            } else if (arr[m] > key) {
                ceil = arr[m]; // possible ceil
                e = m - 1;
            } else {
                floor = arr[m]; // possible floor
                s = m + 1;
            }
        }

        return new int[] { ceil, floor };
    }


    public static int totalRotations(int arr[] ){
        int start = 0;
        int end = arr.length-1;
        while(start<=end){
            int mid = start + (end-start)/2;
            if(mid<arr.length-1 && arr[mid]>arr[mid+1]){
                return mid+1;
            }
            else{
                if(arr[mid]>arr[0]){
                    //left part sorted
                    start = mid+1;
                }
                else{
                    end = mid-1;
                }
            }
        }
        return 0;
    }

}
