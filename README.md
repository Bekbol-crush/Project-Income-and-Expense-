# Project №8 — Income and Expense Parser

## 1. Project Overview

**Income and Expense Parser** is a Java console application designed to process financial transactions from a text file.

The program reads transaction messages, identifies amounts, currencies, transaction types (income or expense), and descriptions. It converts supported currencies into Kyrgyz Som (KGS) and generates a financial report.

The main goal of this project is to practice Java string processing, methods, arrays, and file handling.

## 2. Main Features

- Reads financial transactions from an input file.
- Detects amounts and currencies (USD, EUR, RUB, KGS).
- Recognizes currency symbols such as `$`, `€`, and `₽`.
- Identifies income and expenses using keywords and signs.
- Extracts transaction descriptions.
- Converts currencies into KGS.
- Assigns `Uncategorized` when a description is missing.
- Marks transactions as `UNKNOWN` when the type cannot be identified.
- Shows warnings when information is missing or invalid.
- Calculates total income, total expenses, and net balance.
- Saves the financial report in an output file.

## 3. Technologies Used

The project is developed using:

- Java
- String and StringBuilder
- Arrays
- Methods and loops
- If/else statements
- BufferedReader and FileReader
- FileWriter and PrintWriter

Only standard Java libraries are used.

## 4. Project Structure

```text
IncomeExpenseParser/
│
├── screenshots/
│   ├── input.png
    ├── output.png
    ├── ...
│
├── src/
│   └── Main.java
│
├── tests/
│   ├── input/
│   │   ├── test01_input.txt
│   │   ├── test02_input.txt
│   │   └── ... test10_input.txt
│   │
│   └── output/
│       ├── test01_output.txt
│       ├── test02_output.txt
│       └── ... test10_output.txt
│
└── README.md
```

The `input` folder contains transaction data, while the `output` folder contains the expected results for each test.

## 5. How to Run the Program

1. Open the project in IntelliJ IDEA.
2. Open `Main.java`.
3. Check the input and output file paths in the code.
4. Make sure the required input file exists.
5. Run the `Main` class.
6. Open the output file to view the generated report.

## 6. Algorithms and Methods

The program is divided into separate methods, each responsible for a specific task.

| Method | Description |
|---|---|
| `main()` | Controls the program, reads the input file, writes the output report, and calculates the financial summary. |
| `parseTransaction()` | Processes one transaction and combines the extracted information. |
| `findAmountStart()` | Finds the beginning of the transaction amount. |
| `findAmountEnd()` | Finds the end of the transaction amount. |
| `findCurrency()` | Detects the transaction currency. |
| `findType()` | Identifies whether a transaction is income or expense. |
| `findDescription()` | Extracts and cleans the transaction description. |
| `convertCurrency()` | Converts the amount into KGS using predefined exchange rates. |
| `getTotalIncome()` | Returns the provided income amount. |
| `getTotalExpense()` | Returns the provided expense amount. |
| `isValidCurrency()` | Checks whether a currency is supported. |
| `isValidAmount()` | Checks whether an amount is numeric. |
| `formatAmount()` | Formats an amount to two decimal places. |
| `cleanText()` | Removes leading and trailing spaces. |

The program uses arrays to store currencies and exchange rates. Loops and conditional statements are used to analyze transaction messages.

Some additional helper methods are included for validation and text formatting.

## 7. Testing

The project includes 10 input test files and 10 corresponding output files.

The test files cover different situations:

- Income and expense transactions.
- Different currency formats and symbols.
- Missing currency.
- Missing transaction type.
- Missing descriptions.
- Invalid or incomplete amounts.
- Different word orders.

Each test case has its own input and expected output file.

The program currently reads transactions from `input.txt` and generates a report in `output.txt`. Test files can be used separately to check different input scenarios.

## 8. Problems and Solutions

During development, several challenges were encountered.

**Different transaction formats:** Transaction information can appear in different positions.

**Solution:** Separate methods were created to find amounts, currencies, transaction types, and descriptions.

**Missing information:** Some transactions may not contain all required details.

**Solution:** The program uses `UNKNOWN`, `Uncategorized`, and warning messages to handle incomplete data.

**Currency conversion:** Transactions can use different currencies.

**Solution:** Arrays with predefined exchange rates are used to convert amounts into KGS.

## 9. Limitations and Future Improvements

Current limitations:

- Exchange rates are predefined and must be updated manually.
- The program processes one transaction per line.
- Complex transaction formats may not always be recognized correctly.
- The program currently skips lines starting with `TEMPLATE=` instead of applying custom parsing templates.
- Test files are not processed automatically.

Possible improvements:

- Add support for more currencies.
- Improve transaction recognition and description extraction.
- Implement custom user-defined transaction templates.
- Add automatic processing of all test files.
- Improve input validation and error handling.

## 10. Screenshots

###  Project Structure

![Project Structure](screenshots/project_structure.png)

###  Program Execution

![Program Execution](screenshots/program_execution.png)

###  Generated Financial Report

![Generated Financial Report](screenshots/output.png)


## 11. Project Links

- **GitHub Repository:** https://github.com/Bekbol-crush/Project-Income-and-Expense-.git
- **Presentation:** https://docs.google.com/presentation/d/1AaHenX-OqMd3G75kDe5RYLoEXCfvVC12/edit?usp=drive_link&ouid=102134124774773455038&rtpof=true&sd=true
- **Video Demonstration:** https://drive.google.com/file/d/1Nh1RNa9Cf_0qrT1tLNH4Oy2hLwJa7Jw1/view?usp=drive_link

## 12. Conclusion

The Income and Expense Parser project demonstrates how Java can be used to process unstructured financial information.

The program identifies transaction details, classifies income and expenses, converts currencies into KGS, and generates a financial report.

This project helped develop practical skills in string manipulation, working with methods and arrays, and reading and writing files in Java.