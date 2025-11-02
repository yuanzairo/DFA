import java.util.Scanner;

public class DFA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input: ");
        String input = sc.nextLine();

        String state = "q0";
        boolean invalid = false;

        for (int i = 0; i < input.length(); i++) {
            char symbol = input.charAt(i);

            if (symbol != '0' && symbol != '1') {
                invalid = true;
                break;
            }

            switch (state) {
                case "q0":
                    if (symbol == '0') state = "q1";
                    else state = "q0";
                    break;

                case "q1":
                    if (symbol == '0') state = "q1";
                    else state = "q2";
                    break;

                case "q2":
                    if (symbol == '0') state = "q1";
                    else state = "q0";
                    break;
            }
        }

        if (!invalid && state.equals("q2")) {
            System.out.println("Output: Accepted");
        } else {
            System.out.println("Output: Rejected");
        }
    }
}
