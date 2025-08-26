public class LinearSearch {
    public static int linearSearch(int[] arr, int key)
    {
      int n = arr.length;
        for (int i = 0; i < n; i++) {
            if (key==arr[i]) {
                return i; 
            }
        }
        return -1; 
    }
    public static void main(String[] args) 
    {
        int[] arr = { 10, 20, 30, 40, 50 };
        int key = 10;
        int result = linearSearch(arr, key);
        if (result == -1) {
            System.out.println("Element not found in the array.");
        } else {
            System.out.println("Element found at index: " + result);
        }
    }
}