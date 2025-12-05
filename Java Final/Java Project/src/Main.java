// Dillon Kondylas
// Started 12/01/2025
// CSC-251, Advanced Java Programming
import java.math.BigInteger;
import java.util.Scanner;
import java.util.Date;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        // inputArray {Loan, Interest Rate, Period (Years), Extra Payment}
        // Right now the 0's are not important, just placeholder values to make the array's the right length
        double[] inputArray = {0, 0, 0, 0};


        // Output Array (Base Layer)
        // {Base Info, Monthly info (Changes per iteration)}

        // Output Array (first element) {Rate (Months), Periods (Months), PMT (Payment), Original Interest, Current Interest, Interest Saved, Total Months}
        // Output Array (second element) {Period, Payment, Interest, Principal, Extra Payment, Loan Balance, Total interest}
        double[][] outputArray = {{0, 0, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0}};

        // if true, will repeat the calculator process. If false, the program quits
        boolean repeatCalc = true;


        System.out.println("\n==================================");
        System.out.println("Loan Calculator by Dillon Kondylas");
        System.out.println("==================================\n");

        inputArray = inputPrompt();
        output(outputArray, inputArray);

        // prompts the user if they want another loan calculated
        do {
            String tempInputHolder;
            System.out.println("Would you like to do another calculation? (Y/N)");
            tempInputHolder = scanner.next();
            if (tempInputHolder.equalsIgnoreCase("Y") || tempInputHolder.equalsIgnoreCase("YES")) {
                repeatCalc = true;
                inputArray = inputPrompt();
                output(outputArray, inputArray);
                tempInputHolder = "";
            } else if (tempInputHolder.equalsIgnoreCase("N") || tempInputHolder.equalsIgnoreCase("NO")) {
                System.out.println("\n\n Thank You For Your Time!");
                System.exit(0);
            } else {
                System.out.println("\nPlease enter Yes or No \n");
                tempInputHolder = "";
            }
        } while (repeatCalc);

    }

    // Takes no parameters, prompts the user to enter Loan amount, Interest Rate, payment period, and extra payment,
    // Checls that each input is a number, not 0, not higher than the maximum float value,
    // and then returns a double array with the 4 variables in that order
    public static double[] inputPrompt() {
        BigInteger maxValue = new BigInteger("9007199254740991");
        BigInteger tempBigInt;
        double[] inputArray = {0, 0, 0, 0};
        String tempInputHolder = "";
        Scanner scanner = new Scanner(System.in);
        // Takes input for loan amount and does input validation
        do {
            System.out.println("Please Enter Loan Amount");
            tempInputHolder = scanner.next();
            if (!isNumeric(tempInputHolder)) {
                System.out.println("Please enter a number");
            } else {
                tempBigInt = new BigInteger("" + Math.round(Double.parseDouble(tempInputHolder)));

                if (tempBigInt.compareTo(maxValue) >= 0 ) {
                    tempInputHolder = "Entered Max Value";
                    System.out.println("Nice try, enter a number smaller than 9007199254740991");
                } else {
                    tempInputHolder = "" + (Math.round(Double.parseDouble(tempInputHolder) * 100));
                    tempInputHolder = "" + (Double.parseDouble(tempInputHolder) / 100);
                    inputArray[0] = Double.parseDouble(tempInputHolder);
                    if (inputArray[0] <= 0) {
                        inputArray[0] = 0;
                        tempInputHolder = "Entered 0";
                        System.out.println("Please enter a number greater than 0");
                    }
                }
            }
        } while (!isNumeric(tempInputHolder));
        // Takes input for interest Rate
        do {
            System.out.println("Please Enter Interest Rate");
            tempInputHolder = scanner.next();
            if (!isNumeric(tempInputHolder)) {
                System.out.println("Please enter a number");
            } else {
                tempBigInt = new BigInteger("" + (int)(Double.parseDouble(tempInputHolder)));
                if (tempBigInt.compareTo(maxValue) >= 0 ) {
                    tempInputHolder = "Entered Max Value";
                    System.out.println("Nice try, enter a number smaller than 9007199254740991");
                } else {
                    inputArray[1] = Double.parseDouble(tempInputHolder);
                    tempInputHolder = "" + (Math.round(Double.parseDouble(tempInputHolder) * 100));
                    tempInputHolder = "" + (Double.parseDouble(tempInputHolder) / 100);
                    inputArray[1] = Double.parseDouble(tempInputHolder);
                    if (inputArray[1] <= 0) {
                        inputArray[1] = 0;
                        tempInputHolder = "Entered 0";
                        System.out.println("Please enter a number greater than 0");
                    }
                }
            }
        } while (!isNumeric(tempInputHolder));
        // Takes input for Payment Period and does input validation
        do {
            System.out.println("Please Enter Payment Period (Years)");
            tempInputHolder = scanner.next();
            if (!isNumeric(tempInputHolder)) {
                System.out.println("Please enter a number");
            } else {
                tempBigInt = new BigInteger(Math.round(Double.parseDouble(tempInputHolder)) + "");
                if (tempBigInt.compareTo(maxValue) >= 0 ) {
                    tempInputHolder = "Entered Max Value";
                    System.out.println("Nice try, enter a number smaller than 9007199254740991");
                } else {
                    tempInputHolder = "" + (Math.round(Double.parseDouble(tempInputHolder)));
                    inputArray[2] = (int) (Double.parseDouble(tempInputHolder));
                    if (inputArray[2] <= 0) {
                        inputArray[2] = 0;
                        tempInputHolder = "Entered 0";
                        System.out.println("Please enter a number greater than 0");
                    }
                }
            }
        } while (!isNumeric(tempInputHolder));
        // Takes input for Extra Payment and does input validation
        do {
            System.out.println("Please Enter Extra Payment");
            tempInputHolder = scanner.next();
            if (!isNumeric(tempInputHolder)) {
                System.out.println("Please enter a number");
            } else {
                tempBigInt = new BigInteger(tempInputHolder);
                if (tempBigInt.compareTo(maxValue) >= 0 ) {
                    tempInputHolder = "Entered Max Value";
                    System.out.println("Nice try, enter a number smaller than 9007199254740991");
                } else {
                    tempInputHolder = "" + (Math.round(Double.parseDouble(tempInputHolder) * 100));
                    tempInputHolder = "" + (Double.parseDouble(tempInputHolder) / 100);
                    inputArray[3] = Double.parseDouble(tempInputHolder);
                    if (inputArray[3] <= 0) {
                        inputArray[3] = 0;
                        tempInputHolder = "Entered 0";
                        System.out.println("Please enter a number greater than 0");
                    }
                }
            }
        } while (!isNumeric(tempInputHolder));
        return inputArray;
    }

    // Is run each iteration of the for loop in the output function, changes the values in the outputArray and returns
    // A double[][] which represents the outputArray with new values
    // Takes parameters for inputArray and outputArray
    public static double[][] calculateNumbers(double[][] outputArray, double[] inputArray) {
        outputArray[1][1] = (inputArray[0] * outputArray[0][0]) /
                (1 - (1 / Math.pow(1 + outputArray[0][0], inputArray[2] * 12)));
        outputArray[1][3] = outputArray[1][1] * (1 / Math.pow(1 + outputArray[0][0], inputArray[2] * 12));
        outputArray[1][2] = (outputArray[1][1] - outputArray[1][3]) / 100;
        outputArray[1][5] = outputArray[1][5] - (outputArray[1][3] + outputArray[1][4]);
        outputArray[1][6] = outputArray[1][6] + outputArray[1][2];
        return outputArray;
    }

    // shows the output stats and has a for loop that iterates once for each month of the loan and simulates the changes
    // in payment for each month
    public static void output(double[][] outputArray, double[] inputArray) {
        outputArray[0][0] = Math.round((inputArray[1] / 12) * 10000);
        outputArray[0][0] = outputArray[0][0] / 10000;
        outputArray[0][1] = inputArray[2] * 12;
        //loan * Monthly Rate / (1 - (1 / (1 + Monthly Rate)^(num of years * 12))) = Monthly Payment
        // monthly interest of loan / (1 - (1 / (rate of monthly loan growth from interest which multiplies itself every month)
        // monthly interest of loan / (1 - (multiply this number to the monthly payment to get payment amt without interest)

        // Loan Balance
        outputArray[1][5] = inputArray[0];
        // Payment
        outputArray[1][1] = outputArray[1][5] * outputArray[0][0] / (1 - (1 / Math.pow(1 + outputArray[0][0], inputArray[2] * 12)));
        // Principal
        outputArray[1][3] = outputArray[1][1] * (1 / Math.pow(1 + outputArray[0][0], inputArray[2] * 12));
        // Interest
        outputArray[1][2] = (outputArray[1][1] - outputArray[1][3]) / 100;
        // Extra Payment
        outputArray[1][4] = inputArray[3];
        // Total Interest
        outputArray[1][6] = outputArray[1][6] + outputArray[1][2];
        System.out.println("\n----------------------------------\n");
        System.out.println("==================================");
        System.out.println("|              Stats              |");
        System.out.println("==================================\n");
        Date date = new Date();
        System.out.printf("Loan Date: %1$tB %1$td, %1$tY%n", date);
        System.out.printf("Loan: $ %.2f\n", inputArray[0]);
        System.out.printf("Interest Rate: %.2f\n", inputArray[1]);
        System.out.printf("Monthly Rate: %.4f\n", outputArray[0][0]);
        System.out.printf("Period (Years): %d\n", (int)inputArray[2]);

        System.out.println("__________________________________________________________________________________");
        System.out.println("| Period (Month) | Payment | Interest | Principal | Extra Payment | Loan Balance |");
        System.out.println("----------------------------------------------------------------------------------");
        String spaces = "   ";
        for (int iterator = 0; iterator <= (int)outputArray[0][1]; iterator++) {
            outputArray[1][0] = iterator;
            if (iterator > 8) {
                spaces = "  ";
            }
            if (iterator > 98) {
                spaces = " ";
            }
            if (iterator > 998) {
                spaces = "";
            }
            outputArray = calculateNumbers(outputArray, inputArray);
            if (outputArray[1][5] <= outputArray[1][3] + outputArray[1][4]) {
                System.out.printf("|       %d   " + spaces + "  | %.2f  |     0    |  %.2f  |     %.2f    |     0     |", (int) outputArray[1][0] + 1, outputArray[1][1], outputArray[1][1], outputArray[1][5] - outputArray[1][1]);
                System.out.println("");
                break;
            } else {
                System.out.printf("|       %d   " + spaces + "  | %.2f  |   %.2f  |   %.2f  |     %.2f    |   %.2f   |", (int) outputArray[1][0] + 1, outputArray[1][1], outputArray[1][2], outputArray[1][3], outputArray[1][4], outputArray[1][5]);
                System.out.println("");
            }

        }

        System.out.println("----------------------------------------------------------------------------------\n");
        System.out.printf("Total Payment: $ %.2f\n", (outputArray[0][1] * inputArray[2] * 12));
        System.out.printf("Total Interest: $ %.2f\n", ((outputArray[0][1] * inputArray[2] * 12) - inputArray[0]));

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
