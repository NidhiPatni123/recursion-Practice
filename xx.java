import java.util.Scanner;

public class xx{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // take input from user
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        String result = moveX(str);

        System.out.println("Modified String: " + result);

        sc.close();
    }

    public static String moveX(String str) {
        StringBuilder nonX = new StringBuilder();
        StringBuilder xPart = new StringBuilder();

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == 'x' || str.charAt(i) == 'X') { // handling both x and X
                xPart.append(str.charAt(i));
            } else {
                nonX.append(str.charAt(i));
            }
        }
        return nonX.toString() + xPart.toString();
    }
}
