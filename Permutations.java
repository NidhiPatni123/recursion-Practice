public class Permutations{
    public static void permute(String str,String ans){
        //base case
        if(str.length()==0){
            System.out.println(ans);
            return;
        }
        //recursive function
        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            //remaining string)
            String ros = str.substring(0,i)+str.substring(i+1);
            permute(ros,ans+ch);
        }
        }
          public static void main(String[] args) {
        String s = "ABC";
        System.out.println("All permutations of " + s + " are:");
        permute(s, "");
    }
}
  