# Java worker payroll

A console exercise in inheritance and polymorphism. A common worker type exposes `computePay()`, and each subclass implements a different weekly pay rule. Currency arithmetic uses `BigDecimal` and rounds to two decimal places for display.

## Run

With JDK 11 or newer, compile and launch from the repository root.

```sh
javac WorkersApp.java
java WorkersApp
```

| Menu choice | Pay rule | Example |
| --- | --- | --- |
| 1 · Daily worker | Daily rate × days worked | $85.50 × 4 = $342.00 |
| 2 · Salaried worker | Hourly rate × a fixed 40-hour week | $20.25 × 40 = $810.00 |
| 3 · Exit | Close the program | |

The salaried exercise collects actual hours, but the fixed weekly amount is independent of those hours. These are the two pay rules used in this coursework example.

## Input and verification

Enter each answer on its own line. Rates accept decimal points. A blank name, invalid rate, or invalid day/hour count returns you to the menu. An unfinished record is discarded if input ends. The daily calculation multiplies before rounding, so a rate of 0.335 for three days displays $1.01.

After compiling, run the menu checks with Python 3.

```sh
python -m unittest discover -s tests -v
```
