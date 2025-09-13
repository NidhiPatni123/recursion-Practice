public class x {
    public static int power(int x, int n){
        //base case
        if(n==0){
            return 1;
        }
        //recursive function
        return x*power(x,n-1);
    }
     public static void main(String[] args) {
        int x = 2;
        int n = 5;  // Example: 2^5
        int result = power(x, n);
        System.out.println(x + " raised to the power " + n + " is: " + result);
    }

}
