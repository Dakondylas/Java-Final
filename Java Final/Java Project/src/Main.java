// Dillon Kondylas
// Started 12/01/2025
// CSC-251, Advanced Java Programming
import java.math.BigInteger;
import java.util.Scanner;

public class Main {
    private static final Scanner INPUT_SCANNER = new Scanner(System.in);

    public static void main(String[] args) {

        // inputs array {loanAmount, annualInterestRate, periodYears, extraPayment}
        double[] inputs = {0, 0, 0, 0};

        // placeholder kept for legacy structure (not heavily used now)
        double[][] statsPlaceholder = {{0, 0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0}};

        boolean repeatCalculation = true;

        System.out.println("\n==================================");
        System.out.println("Loan Calculator by Dillon Kondylas");
        System.out.println("==================================\n");

        inputs = inputPrompt();
        output(statsPlaceholder, inputs);

        // prompts the user to enter yes or no depending on if they want to do another calculation
        do {
            String userInput;
            System.out.println("Would you like to do another calculation? (Y/N)");
            userInput = INPUT_SCANNER.next();
            if (userInput.equalsIgnoreCase("Y") || userInput.equalsIgnoreCase("YES")) {
                repeatCalculation = true;
                inputs = inputPrompt();
                output(statsPlaceholder, inputs);
                userInput = "";
            } else if (userInput.equalsIgnoreCase("N") || userInput.equalsIgnoreCase("NO")) {
                System.out.println("\n\n Thank You For Your Time!");
                INPUT_SCANNER.close();
                System.exit(0);
            } else {
                System.out.println("\nPlease enter Yes or No \n");
                userInput = "";
            }
        } while (repeatCalculation);

    }

    // Prompts and validates user input for loan parameters
    public static double[] inputPrompt() {
        BigInteger maxAllowed = new BigInteger("9007199254740991");
        BigInteger bigIntValue;
        double[] inputsLocal = {0, 0, 0, 0};
        String userInput = "";

        // Loan amount
        do {
            System.out.println("Please Enter Loan Amount");
            userInput = INPUT_SCANNER.next();
            if (userInput.contains("$")) {
                userInput = userInput.replace("$", "");
            }
            if (userInput.contains(",")) {
                userInput = userInput.replace(",", "");
            }
            if (!isNumeric(userInput)) {
                System.out.println("Please enter a number");
            } else {
                bigIntValue = new BigInteger("" + Math.round(Double.parseDouble(userInput)));
                if (bigIntValue.compareTo(maxAllowed) >= 0 ) {
                    userInput = "Entered Max Value";
                    System.out.println("Nice try, enter a number smaller than 9007199254740991");
                } else {
                    userInput = "" + (Math.round(Double.parseDouble(userInput) * 100));
                    userInput = "" + (Double.parseDouble(userInput) / 100);
                    inputsLocal[0] = Double.parseDouble(userInput);
                    if (inputsLocal[0] <= 0) {
                        inputsLocal[0] = 0;
                        userInput = "Entered 0";
                        System.out.println("Please enter a number greater than 0");
                    }
                }
            }
        } while (!isNumeric(userInput));

        // Interest rate
        do {
            System.out.println("Please Enter Interest Rate");
            userInput = INPUT_SCANNER.next();
            if (userInput.contains("%")) {
                userInput = userInput.replace("%", "");
            }
            if (userInput.contains(",")) {
                userInput = userInput.replace(",", "");
            }
            if (!isNumeric(userInput)) {
                System.out.println("Please enter a number");
            } else {
                bigIntValue = new BigInteger("" + (int)(Double.parseDouble(userInput)));
                if (bigIntValue.compareTo(maxAllowed) >= 0 ) {
                    userInput = "Entered Max Value";
                    System.out.println("Nice try, enter a number smaller than 9007199254740991");
                } else {
                    inputsLocal[1] = Double.parseDouble(userInput);
                    userInput = "" + (Math.round(Double.parseDouble(userInput) * 100));
                    userInput = "" + (Double.parseDouble(userInput) / 100);
                    inputsLocal[1] = Double.parseDouble(userInput);
                    if (inputsLocal[1] <= 0) {
                        inputsLocal[1] = 0;
                        userInput = "Entered 0";
                        System.out.println("Please enter a number greater than 0");
                    }
                }
            }
        } while (!isNumeric(userInput));

        // Payment period (years)
        do {
            System.out.println("Please Enter Payment Period (Years)");
            userInput = INPUT_SCANNER.next();

            if (userInput.contains(",")) {
                userInput = userInput.replace(",", "");
            }
            if (!isNumeric(userInput)) {
                System.out.println("Please enter a number");
            } else {
                bigIntValue = new BigInteger(Math.round(Double.parseDouble(userInput)) + "");
                if (bigIntValue.compareTo(maxAllowed) >= 0 ) {
                    userInput = "Entered Max Value";
                    System.out.println("Nice try, enter a number smaller than 9007199254740991");
                } else {
                    userInput = "" + (Math.round(Double.parseDouble(userInput)));
                    inputsLocal[2] = (int) (Double.parseDouble(userInput));
                    if (inputsLocal[2] <= 0) {
                        inputsLocal[2] = 0;
                        userInput = "Entered 0";
                        System.out.println("Please enter a number greater than 0");
                    }
                }
            }
        } while (!isNumeric(userInput));

        // Extra payment
        do {
            System.out.println("Please Enter Extra Monthly Payment");
            userInput = INPUT_SCANNER.next();
            if (userInput.contains("$")) {
                userInput = userInput.replace("$", "");
            }
            if (userInput.contains(",")) {
                userInput = userInput.replace(",", "");
            }
            if (!isNumeric(userInput)) {
                System.out.println("Please enter a number");
            } else {
                bigIntValue = new BigInteger(userInput);
                if (bigIntValue.compareTo(maxAllowed) >= 0 ) {
                    userInput = "Entered Max Value";
                    System.out.println("Nice try, enter a number smaller than 9007199254740991");
                } else {
                    userInput = "" + (Math.round(Double.parseDouble(userInput) * 100));
                    userInput = "" + (Double.parseDouble(userInput) / 100);
                    inputsLocal[3] = Double.parseDouble(userInput);
                    if (inputsLocal[3] < 0) {
                        inputsLocal[3] = 0;
                        userInput = "Entered 0";
                        System.out.println("Please enter a number equal to or greater than 0");
                    }
                }
            }
        } while (!isNumeric(userInput));

        return inputsLocal;
    }

    // shows the output stats and prints amortization scenarios
    public static void output(double[][] statsPlaceholder, double[] inputs) {
        // compute monthly rate and payments
        double monthlyRate = inputs[1] / 1200.0; // interest percent to monthly decimal
        int totalMonths = ((int) inputs[2]) * 12;
        statsPlaceholder[0][0] = monthlyRate;
        statsPlaceholder[0][1] = totalMonths;

        // compute standard monthly payment
        double scheduledMonthlyPayment = inputs[0] * monthlyRate / (1 - (1 / Math.pow(1 + monthlyRate, totalMonths)));

        // Original loan (no extra)
        double originalTotalPayment = scheduledMonthlyPayment * totalMonths;
        double originalTotalInterest = originalTotalPayment - inputs[0];

        // print scenarios
        if (inputs[3] <= 0) {
            System.out.println("---------------------------------------------------------------------------------");
            printScenario("$0 EXTRA PAYMENT", inputs[0], inputs[1], monthlyRate, totalMonths, scheduledMonthlyPayment, 0.0, false, originalTotalInterest);
        } else {
            System.out.println("---------------------------------------------------------------------------------");
            printScenario("$0 EXTRA PAYMENT", inputs[0], inputs[1], monthlyRate, totalMonths, scheduledMonthlyPayment, 0.0, false, originalTotalInterest);
            System.out.println("---------------------------------------------------------------------------------");
            printScenario("$" + (int)inputs[3] + " EXTRA PAYMENT ONCE", inputs[0], inputs[1], monthlyRate, totalMonths, scheduledMonthlyPayment, inputs[3], false, originalTotalInterest);
            System.out.println("---------------------------------------------------------------------------------");
            printScenario("$" + (int)inputs[3] + " EXTRA PAYMENT MONTHLY", inputs[0], inputs[1], monthlyRate, totalMonths, scheduledMonthlyPayment, inputs[3], true, originalTotalInterest);
        }
    }

    // Helper to print a single Loan scenario
    public static void printScenario(String scenarioTitle, double loanAmount, double annualInterestRate, double monthlyInterestRate, int loanTermMonths,
                                     double scheduledMonthlyPayment, double extraPaymentAmount, boolean applyExtraEveryMonth, double originalTotalInterest) {
        System.out.println();
        System.out.println(scenarioTitle);
        System.out.printf("\tLoan\t $%,.2f \t\t\n", loanAmount);
        System.out.printf("\tInterest Rate\t%.2f%%\t\t\n", annualInterestRate);
        System.out.printf("\tRate (Monthly)\t%.2f%%\t\t\n", monthlyInterestRate * 100);
        System.out.printf("\tPeriods (Years)\t%d\t\t\n", loanTermMonths / 12);
        System.out.println("=====================================================================================================");
        System.out.println("|\tPeriod (Month)\t|\tPayment\t|\tInterest\t|\tPrincipal\t|\tExtra Pmt\t|\tLoan Balance\t|");
        System.out.println("=====================================================================================================");

        // initial balance row
        System.out.printf("|\t   0\t\t\t|\t\t\t|\t\t\t\t|\t\t\t\t|\t\t\t\t|  %,14.2f\t|\n", loanAmount);

        double remainingBalance = loanAmount;
        int currentMonth = 0;
        double accumulatedInterest = 0.0;
        double accumulatedPaid = 0.0;

        while (remainingBalance > 0.0001) {
            currentMonth++;
            double monthlyInterest = remainingBalance * monthlyInterestRate;
            double monthlyPayment = scheduledMonthlyPayment;
            double extraPaymentThisMonth = 0.0;
            if (applyExtraEveryMonth) {
                extraPaymentThisMonth = extraPaymentAmount;
            } else if (currentMonth == 1 && extraPaymentAmount > 0) {
                extraPaymentThisMonth = extraPaymentAmount;
            }
            double scheduledTotalPayment = monthlyPayment + extraPaymentThisMonth;
            // if this is the final payment, cap it to pay off loan
            if (remainingBalance + monthlyInterest <= scheduledTotalPayment) {
                double finalPaymentAmount = remainingBalance + monthlyInterest;
                double principalPaidThisMonth = finalPaymentAmount - monthlyInterest;
                accumulatedInterest += monthlyInterest;
                remainingBalance -= principalPaidThisMonth;
                accumulatedPaid += finalPaymentAmount;
                String extraString = extraPaymentThisMonth > 0.0 ? String.format("%,.2f", extraPaymentThisMonth) : "";
                System.out.printf("|\t%4d\t\t\t|%10s\t|\t%7s\t\t|\t%9s\t|\t%11s |\t%13s\t|\n",
                        currentMonth,
                        String.format("%,.2f", roundToCents(finalPaymentAmount)),
                        String.format("%,.2f", roundToCents(monthlyInterest)),
                        String.format("%,.2f", roundToCents(principalPaidThisMonth)),
                        extraString,
                        String.format("%,.2f", roundToCents(Math.max(0.0, remainingBalance))));
                System.out.println("=====================================================================================================");
                break;
            } else {
                double principalPaidThisMonth = monthlyPayment - monthlyInterest + extraPaymentThisMonth;
                accumulatedInterest += monthlyInterest;
                remainingBalance -= principalPaidThisMonth;
                accumulatedPaid += monthlyPayment + extraPaymentThisMonth;
                String extraString = extraPaymentThisMonth > 0.0 ? String.format("%,.2f", extraPaymentThisMonth) : "";
                System.out.printf("|\t%4d\t\t\t|%10s\t|\t%7s\t\t|\t%9s\t|\t%11s |\t%13s\t|\n",
                        currentMonth,
                        String.format("%,.2f", roundToCents(monthlyPayment)),
                        String.format("%,.2f", roundToCents(monthlyInterest)),
                        String.format("%,.2f", roundToCents(monthlyPayment - monthlyInterest)),
                        extraString,
                        String.format("%,.2f", roundToCents(Math.max(0.0, remainingBalance))));
            }
            if (currentMonth > loanTermMonths + 1000) { // safety
                break;
            }
        }

        double interestSaved = originalTotalInterest - accumulatedInterest;
        // total payment line (similar placement to example)
        System.out.printf("\t\t\t\t\t $%,.2f\n\n", accumulatedPaid);
        System.out.printf("\tOriginal Interest\t $%,.2f \t\n", originalTotalInterest);
        System.out.printf("\tCurrent Interest\t $%,.2f \t\n", accumulatedInterest);
        if (Math.abs(interestSaved) < 0.005) {
            System.out.printf("\tInterest Saved\t $(0.00)\t\n");
        } else {
            System.out.printf("\tInterest Saved\t $%,.2f \t\n", interestSaved);
        }
        System.out.printf("\tTotal months\t%d\t\n", currentMonth);
    }

    private static double roundToCents(double v) {
        return Math.round(v * 100.0) / 100.0;
    }

    // simple function I got from https://stackoverflow.com/questions/1102891/how-to-check-if-a-string-is-numeric-in-java
    // takes one string parameter and returns true if the string is all numeric and false if not
    public static boolean isNumeric(String str) {
        try {
            Double.parseDouble(str);
            return true;
        } catch(NumberFormatException e){
            return false;
        }
    }

}
