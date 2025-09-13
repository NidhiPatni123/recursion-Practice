public class occurence {
    public static void main(String[] args){
        String str ="hello";
        char target ='l';
        int first =-1, last=-1;
        for(int i=0;i<str.length();i++){
            if (str.charAt(i) == target) {
                if (first == -1) {
                    first = i; // first time found
                }
                last = i; // update last every time
            }
        }
         if (first == -1) {
            System.out.println("Character '" + target + "' not found in the string.");
        } else {
            System.out.println("First occurrence of '" + target + "' at index: " + first);
            System.out.println("Last occurrence of '" + target + "' at index: " + last);
        }
    }
}
        
