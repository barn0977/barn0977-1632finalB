import java.util.ArrayList;

public class Computation {
    public static void mathCalculation(String input, int index, String expression, ArrayList<String> storage) {

        if (index == input.length()) {
            if (checker(expression) == 2000 && !storage.contains(expression)) {
                storage.add(expression);
            }
            return;
        }
        for (int i = index; i < input.length(); i++) {
            String number = input.substring(index, i+1);

            if (index == 0) {
                mathCalculation(input, i+1, number, storage);
            }
            else {
                mathCalculation(input, i+1, expression + "+" + number, storage);
                mathCalculation(input, i+1, expression + "-" + number, storage);
                mathCalculation(input, i+1, expression + "*" + number, storage);
            }
        }
    }
    public static long checker(String expression) {
        int index = 0;
        int start = index;

        while (index < expression.length() && Character.isDigit(expression.charAt(index))) {
            index++;
        }
        long number = Long.parseLong(expression.substring(start, index));

        long total = 0;
        long term = number;

        while (index < expression.length()) {
            char operator = expression.charAt(index);
            index++;
            start = index;

            while (index < expression.length() && Character.isDigit(expression.charAt(index))) {
                index++;
            }
            number = Long.parseLong(expression.substring(start, index));

            if (operator == '*') {
                term *= number;
            } else if (operator == '+') {
                total += term;
                term = number;
            } else if (operator == '-') {
                total += term;
                term = -number;
            }
        }
        return total + term;
    }
}