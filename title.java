public class title {
    public static int countWays(int n,int m){
        //base case
        if(n<m) return 1;
        if(n==m)return 2;
          // Recurrence
        return countWays(n - 1, m) + countWays(n - m, m);
    }
      public static void main(String[] args) {
        int n = 4, m = 2;
        System.out.println("Number of ways to tile " + n + "x" + m + " floor: " + countWays(n, m));
    }
}
   