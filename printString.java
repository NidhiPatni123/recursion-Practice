public class printString {
    public static void printReverse(String str,int index){
        //base case
        if(index<0){
            return;
        }
        System.out.print(str.charAt(index));
        printReverse(str,index-1);
    }
     public static void main(String[] args) {
        String str = "NIDHI PATNI";
        System.out.println("Original String: " + str);
        System.out.print("Reversed String: ");
        printReverse(str, str.length() - 1);
    }
}
    
