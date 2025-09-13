public class sort {
    public static void main(String[] args){
        int[] arr={1,3,5,17,9};
        if(isSorted(arr)){
            System.out.println("The array is sorted");
        }
        else{
            System.out.println("the array is not sorted");
        }
        }
  // Function to check if array is sorted in ascending order
    public static boolean isSorted(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                return false; // not sorted
            }
        }
        return true; // sorted
    }
}

    