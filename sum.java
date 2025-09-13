public class sum {
    public static int printsum(int n ){
        //base case
        if(n==0){
            return 0;
        }
        //recursive function
        return n + printsum(n-1);
    }
     public static void main(String[] args) {
        int n = 5;  // Example: first 5 natural numbers
        int result = printsum(n);
        System.out.println("Sum of first " + n + " natural numbers is: " + result);
    }
}
    
