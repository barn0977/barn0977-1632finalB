import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String decision;
        String number;
        while (true) {
            System.out.println(" ----------- Computation Calculator To 2000 ----------- ");
            System.out.println("1.) Calculate A Number For Possible Solutions To 2000   ");
            System.out.println("2.)                Exit Program                         ");
            System.out.print("Select A Choice: ");
            decision = scanner.next();
            if (decision.equals("1")) {
                int numCase = 1;
                while (true) {
                    ArrayList<String> storage = new ArrayList<>();
                    System.out.println("\nEnter A Number Between 1 - 9 Digits");
                    System.out.print("Type BACK Go Back To Menu \n");
                    System.out.print("Enter A Value: ");

                    number = scanner.next();
                    if (number.endsWith("=")) {
                        number = number.substring(0, number.length() -1);
                        if (number.matches("[0-9]{1,9}")) {
                            System.out.println("\nProblem " + numCase);
                            Computation.mathCalculation(number, 0, "", storage);

                            if (storage.isEmpty()) {
                                System.out.print("  IMPOSSIBLE\n");

                            }else {
                                for (String solution : storage) {
                                    System.out.println("  " +solution + "=");
                                }
                            }
                            numCase ++;
                        }
                    }

                    else {
                        System.out.print("\nPlease Enter A Number Within The Range");
                        System.out.println("\nDon't Forget The = At The End Of The Numbers");
                    }
                    if (number.equals("BACK")) {
                        break;
                    }
                    if (number.equals("=")) {
                        break;
                    }
                }
            }
            if (decision.equals("2")) {
                System.out.print("Closing Program...");
                break;
            } else if (!decision.equals("1")) {
                System.out.print("\n ----------- Please Select From The Options -----------\n");
            }
        }
    }
}