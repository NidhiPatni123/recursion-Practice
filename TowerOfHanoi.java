public class TowerOfHanoi {
    public static void solveHanoi(int n,char source ,char helper,char destination){
        //base case
        if(n==1){
            System.out.println("Move  disk 1 from"+source+ "to"+destination);
            return;
        }
        //move karengey source to helper
        solveHanoi(n-1,source,destination,helper);
        //move source to destination
        System.out.println("Move disk " + n + " from " + source + " to " + destination);
         solveHanoi(n - 1, helper, source, destination);
    }
    public static void main(String[] args) {
        int n = 3; // Number of disks
        System.out.println("Steps to solve Tower of Hanoi with " + n + " disks:");
        solveHanoi(n, 'S', 'H', 'D'); // S=Source, H=Helper, D=Destination
    }
}

        
        