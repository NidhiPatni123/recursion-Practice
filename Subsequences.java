public class Subsequences {
  public static void main(String[] args) {
      String str="abc";
      System.out.println("Print all subsequences:");
      printSubsequences(str,0,"");
}
public static void printSubsequences(String str,int index,String current){
    //base case
    if(index==str.length()){
        System.out.println(current);
        return;
    }
    // Choice 1: include current character
        printSubsequences(str, index + 1, current + str.charAt(index));

        // Choice 2: exclude current character
        printSubsequences(str, index + 1, current);
    }
}
