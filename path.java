public class path {
    public static int countPaths(int n,int m){
        //base case
        if(n==0 || m==0){
            return 1;
        }
        //recursive case
        return countPaths(n-1,m)+countPaths(n,m-1);
        }
        public static void main(String[] args) {
        int n = 2, m = 2; // grid of size 3x3
        System.out.println("Total paths: " + countPaths(n, m));
    }
}
   