# Java Employee Pay

A small Java program that models employees as objects and works out their pay. Each employee has a name, an hourly rate, hours worked, and whether they're in good standing. Employees in good standing get a $100 bonus.

I wrote this code during a class lab. This README was written by Claude (an AI assistant).

## Java ideas it shows

- **Classes and objects:** `Employee` is the blueprint, and `main` makes two employees from it
- **Two constructors:** a default one that fills in blank values, and one that takes all four values
- **`public` vs. `private` fields:** `Name` is public, while pay rate, hours, and standing are private
- **`static` fields:** `Job` and `counter` belong to the class itself, not to any single employee; `counter` goes up each time an employee is made
- **Methods:** `CalculatePay()` returns hours × rate (plus the bonus), and `toString()` builds the printout

## Sample output

```
Welcome to Walmart's Employee Page: 
Employee #1: 
Name: Charles
Good Standing: Yes (+100 bonus)
Total Pay: $1350.0
Employee #2: 
Name: Nick
Bad Standing: No (No Bonus)
Total Pay: $400.0
```

## Run it

```
javac -d bin src/Employee.java
java -cp bin Employee
```
