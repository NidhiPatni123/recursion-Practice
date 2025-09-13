public class Print5 {
    public static void  printNumb(int n){ // n =5  //n=4
        //base case
        if(n==0){ // n is not equal to 5 to base case skip 
            return;//same skip hoga
        }
        System.out.println(n); //n=5 //n=4
        printNumb(n-1);//4 3//
    }
    public static void main(String args[]){
        int n=5;
        printNumb(n);
    }   
}
