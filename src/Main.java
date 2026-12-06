import java.util.Locale;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;

public class Main {

    static String[] currencies = {"USD", "EUR", "RUB", "KGS"};
    static double[] rates = {87.0, 95.0, 0.95, 1.0};

    public static void main(String[] args) {

        String inputFile = "input.txt";
        String outputFile = "output.txt";

        double totalIncome = 0;
        double totalExpense = 0;
        int flagged = 0;
        int count = 0;

        try {
            BufferedReader reader = new BufferedReader(
                    new FileReader(inputFile));

            PrintWriter writer = new PrintWriter(
                    new FileWriter(outputFile));

            writer.println("=== PARSED TRANSACTIONS ===");
            writer.println();

            String line;

            while ((line = reader.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                if (line.trim().toUpperCase().startsWith("TEMPLATE=")) {
                    continue;
                }

                String[] transaction = parseTransaction(line);

                count++;

                String type = transaction[0];
                String amountText = transaction[1];
                String currency = transaction[2];
                String convertedText = transaction[3];
                String note = transaction[4];
                String warning = transaction[5];

                writer.println(count + ". [" + type + "] | Amount: "
                        + amountText + " " + currency
                        + " (" + convertedText + " KGS)"
                        + " | Note: " + note + warning);

                if (!warning.isEmpty()) {
                    flagged++;
                }

                if (type.equals("INCOME")
                        && !convertedText.equals("INVALID")) {

                    totalIncome += Double.parseDouble(convertedText);

                } else if (type.equals("EXPENSE")
                        && !convertedText.equals("INVALID")) {

                    totalExpense += Double.parseDouble(convertedText);
                }
            }

            writer.println();
            writer.println("=== FINANCIAL SUMMARY (Base: KGS) ===");
            writer.printf(Locale.US, "Total Income: %.2f KGS%n", totalIncome);

            writer.printf(Locale.US, "Total Outcome: %.2f KGS%n", totalExpense);

            writer.printf(Locale.US, "Net Balance: %+,.2f KGS%n",
                    totalIncome - totalExpense);
            writer.println("Skipped/Flagged Entries: " + flagged);

            reader.close();
            writer.close();

            System.out.println("Program finished successfully.");
            System.out.println("Transactions: " + count);
            System.out.println("Report: " + outputFile);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static String[] parseTransaction(String line) {

        String[] result = new String[6];

        int start = findAmountStart(line);
        int end = findAmountEnd(line, start);

        String amountText = "INVALID";
        double amount = 0;
        boolean validAmount = false;

        if (start != -1 && end != -1) {

            String number = line.substring(start, end);
            number = number.replace(",", ".");

            try {
                amount = Math.abs(Double.parseDouble(number));
                amountText = String.format(Locale.US, "%.2f", amount);
                validAmount = true;
            } catch (Exception e) {
                validAmount = false;
            }
        }

        String currency = findCurrency(line);
        String type = findType(line, start);
        String note = findDescription(line, start, end);

        String warning = "";

        if (!validAmount) {
            warning += " [Warning: Missing or invalid amount]";
        }

        if (currency.equals("???")) {
            warning += " [Warning: Missing currency]";
        }

        if (type.equals("UNKNOWN")) {
            warning += " [Warning: Missing transaction type]";
        }

        if (note.isEmpty()) {
            note = "Uncategorized";
        }

        String converted = "INVALID";

        if (validAmount && !currency.equals("???")) {
            converted = String.format(Locale.US, "%.2f",
                    convertCurrency(amount, currency));
        }

        result[0] = type;
        result[1] = amountText;
        result[2] = currency;
        result[3] = converted;
        result[4] = note;
        result[5] = warning;

        return result;
    }

    public static int findAmountStart(String text) {

        for (int i = 0; i < text.length(); i++) {

            if (text.charAt(i) >= '0'
                    && text.charAt(i) <= '9') {

                if (i > 0 && (text.charAt(i - 1) == '-'
                        || text.charAt(i - 1) == '+')) {
                    return i - 1;
                }

                return i;
            }
        }

        return -1;
    }

    public static int findAmountEnd(String text, int start) {

        if (start == -1) {
            return -1;
        }

        int i = start;

        if (text.charAt(i) == '+' || text.charAt(i) == '-') {
            i++;
        }

        while (i < text.length()) {

            char c = text.charAt(i);

            if ((c >= '0' && c <= '9')
                    || c == '.' || c == ',') {
                i++;
            } else {
                break;
            }
        }

        return i;
    }

    public static String findCurrency(String text) {

        String lower = text.toLowerCase();

        if (lower.contains("usd") || text.contains("$")) {
            return "USD";
        }

        if (lower.contains("eur") || text.contains("€")) {
            return "EUR";
        }

        if (lower.contains("rub") || text.contains("₽")) {
            return "RUB";
        }

        if (lower.contains("kgs") || lower.contains("som")
                || lower.contains("сом") || lower.contains("с.")
                || lower.contains("сум")) {
            return "KGS";
        }

        return "???";
    }

    public static String findType(String text, int start) {

        String lower = text.toLowerCase();

        if (lower.contains("paid")
                || lower.contains("spent")
                || lower.contains("bought")) {
            return "EXPENSE";
        }

        if (lower.contains("received")
                || lower.contains("salary")
                || lower.contains("bonus")) {
            return "INCOME";
        }

        if (start != -1) {

            if (text.charAt(start) == '+') {
                return "INCOME";
            }

            if (text.charAt(start) == '-') {
                return "EXPENSE";
            }
        }

        return "UNKNOWN";
    }

    public static String findDescription(
            String text, int start, int end) {

        String note = text;

        if (start != -1 && end != -1) {
            note = note.substring(0, start)
                    + " " + note.substring(end);
        }

        note = note.replace("$", " ");
        note = note.replace("€", " ");
        note = note.replace("₽", " ");
        note = note.replace("+", " ");
        note = note.replace("-", " ");

        note = note.replace("USD", " ");
        note = note.replace("usd", " ");
        note = note.replace("EUR", " ");
        note = note.replace("eur", " ");
        note = note.replace("RUB", " ");
        note = note.replace("rub", " ");
        note = note.replace("KGS", " ");
        note = note.replace("kgs", " ");

        note = note.replace("сом", " ");
        note = note.replace("сомов", " ");
        note = note.replace("som", " ");
        note = note.replace("с.", " ");

        note = note.replace("received", " ");
        note = note.replace("Received", " ");
        note = note.replace("paid", " ");
        note = note.replace("Paid", " ");
        note = note.replace("spent", " ");
        note = note.replace("Spent", " ");
        note = note.replace("bought", " ");
        note = note.replace("Bought", " ");

        note = note.replace("for", " ");

        note = note.trim();

        StringBuilder clean = new StringBuilder();

        for (int i = 0; i < note.length(); i++) {

            char c = note.charAt(i);

            if (c != ' ' || clean.length() == 0
                    || clean.charAt(clean.length() - 1) != ' ') {
                clean.append(c);
            }
        }

        return clean.toString().trim();
    }

    public static double convertCurrency(
            double amount, String currency) {

        for (int i = 0; i < currencies.length; i++) {

            if (currencies[i].equals(currency)) {
                return amount * rates[i];
            }
        }

        return 0;
    }

    public static double getTotalIncome(double amount) {
        return amount;
    }

    public static double getTotalExpense(double amount) {
        return amount;
    }

    public static boolean isValidCurrency(String currency) {

        for (int i = 0; i < currencies.length; i++) {

            if (currencies[i].equals(currency)) {
                return true;
            }
        }

        return false;
    }

    public static boolean isValidAmount(String amount) {

        try {
            Double.parseDouble(amount);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static String formatAmount(double amount) {
        return String.format("%.2f", amount);
    }

    public static String cleanText(String text) {
        return text.trim();
    }
}