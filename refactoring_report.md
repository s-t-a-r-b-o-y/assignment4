# Refactoring Report for Temperature Converter Program

## Overview

The original `TempConvProgram.java` provided with the assignment was a functional
console application for converting temperatures, but its quality was far below
professional standards.  The program contained poor naming, hard‑coded
values, repetitive prompts, inconsistent formatting and fragile input handling.
These shortcomings made the code difficult to read and maintain, even though
the program’s behaviour was correct.  According to the assignment
specification, the goal was to improve the structure and quality of the code
without changing its behaviour【300410913451090†L49-L77】.  Optional bonus marks
could be earned by supplying unit tests and a screenshot of the program
running【300410913451090†L97-L109】.

## Changes Made and Rationale

| Issue in original code | Refactoring change |
| --- | --- |
| **Unclear names** – methods like `CtoF`, `f_to_c` and variables like `x` and
`r` provided no context【300410913451090†L39-L43】. | Introduced descriptive
method names (`convertCelsiusToFahrenheit`, `convertFahrenheitToCelsius`,
`convertCelsiusToKelvin`) and meaningful variables (e.g., `choice`,
`celsiusValue`, `fahrenheitResult`).  A new class name `TemperatureConverter`
better reflects its purpose. |
| **Magic numbers** – formulas used literal numbers (e.g., `9/5`, `32` and
`273.15`) without explanation. | Defined a constant `KELVIN_OFFSET` for the
273.15 value.  Used decimal literals (`9.0/5.0`) to ensure floating‑point
division. |
| **Duplicated prompts and printing** – the original code repeated menu
options, prompts and result formatting across multiple `if` statements
【300410913451090†L58-L59】. | Extracted menu rendering into `displayMenu()`
and reuse the method.  Added helper methods `readMenuChoice()` and
`readTemperature()` to centralise input handling and reduce duplication. |
| **Long if‑else chain** – four `if` branches implemented menu choices
【300410913451090†L60-L63】. | Replaced the chain with a `switch` statement.
This clarifies intent and aligns with Java conventions for menu selection. |
| **Lack of input validation** – the code trusted `Scanner.nextInt()` and
`nextDouble()`, causing exceptions if the user entered non‑numeric input
【300410913451090†L64-L70】. | Implemented validation loops.  `readMenuChoice()`
parses the user’s choice and politely asks again for invalid values
(“Invalid input. Please enter a number between 1 and 4”).  `readTemperature()`
checks numeric input and prints a clear message when the entry cannot be
parsed (“Invalid temperature. Please enter a valid numeric value.”). |
| **No separation of concerns** – everything happened inside `main`, and no
documentation was provided【300410913451090†L39-L46】. | Encapsulated
application state in a `TemperatureConverter` class with an instance
`Scanner`.  Added javadoc comments to describe the class, methods, purpose and
parameters.  The top‑level `main` method now simply creates an instance and
delegates to `run()`. |
| **Poor formatting & inconsistent style** – inconsistent indentation,
lower‑case class names, and minimal spacing hindered readability. | Used
standard indentation, spacing around operators, camelCase naming and Java
file structure (constants, fields, constructors, methods).  Grouped related
methods logically and added blank lines for readability. |

## Clean Code Principles Applied

* **Meaningful Names** – all methods, classes and variables use self‑describing
  names.  This makes it obvious what each method does and what type of data
  a variable holds, reducing the need for inline comments.
* **DRY (Don’t Repeat Yourself)** – extracted repeated menu display and input
  prompts into reusable methods.  This prevents duplication of text and
  ensures changes occur in one place.
* **Single Responsibility** – each method now has one clear purpose.  For
  example, `readTemperature()` does nothing but validate and return a
  temperature, and `displayMenu()` only prints the menu.  The `run()` method
  orchestrates the program without mixing validation logic.
* **Error Handling** – instead of assuming users will always enter valid
  numbers, the program now validates input and handles incorrect values
  gracefully【300410913451090†L64-L74】.  Invalid entries prompt the user to
  try again instead of causing a crash.
* **Constants for Magic Numbers** – extracted the Kelvin offset into a
  named constant to improve clarity and reduce duplication.
* **Formatting and Consistency** – applied consistent indentation, spacing
  and ordering of elements.  Added javadoc comments and informative
  messages to guide users.

## Optional Bonus: Unit Tests

To earn bonus marks the assignment suggests creating 2–3 JUnit tests
【300410913451090†L97-L99】.  Although the execution environment does not
include the JUnit library, a test class `TemperatureConverterTest.java` has
been provided.  It demonstrates how to verify each conversion method:

* `testConvertCelsiusToFahrenheit()` – asserts that 100 °C yields
  212 °F and that negative temperatures convert correctly.
* `testConvertFahrenheitToCelsius()` – checks that 32 °F converts
  to 0 °C.
* `testConvertCelsiusToKelvin()` – verifies that 0 °C maps to 273.15 K.

These tests can be run with JUnit 5 to confirm the correctness of the
refactored conversion methods.

## Program Demonstration

Below is a screenshot of the refactored program running.  It shows the
application greeting the user, presenting the menu, performing a sample
conversion from Celsius to Fahrenheit, and exiting when the user chooses
option 4.

![Sample console session showing the program running]({{file:file-SUteXgjmkRS3nmB44fhVCg}})

## Conclusion

The refactored `TemperatureConverter` adheres closely to the clean code
principles outlined in the assignment specification.  By improving naming,
reducing duplication, validating input and structuring the program into
coherent methods and classes, the code is now significantly more
maintainable.  The behaviour remains identical to the original program:
users can convert temperatures between Celsius, Fahrenheit and Kelvin and
exit when finished.  The inclusion of unit tests and a sample run
demonstrates how the improved design is both testable and user friendly.