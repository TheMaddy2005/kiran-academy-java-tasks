# Kiran Academy - Java Class Tasks (4 to 14)

## Packages and files

| Task | Package / folder | Files |
|------|------------------|-------|
| 4. Print the count of objects created of a class | `task4` | `Counter.java`, `Task4Main.java` |
| 5. Class `Car` with encapsulation and both constructors | `task5` | `Car.java`, `Task5Main.java` |
| 6. Class `Book` with encapsulation and both constructors | `task6` | `Book.java`, `Task6Main.java` |
| 7. 09-12 session, Task 1: class `Book` with three constructors | `task7` | `Book.java`, `Task7Main.java` |
| 8. 09-12 session, Task 2: class `Account` with constructor validation | `task8` | `Account.java`, `Task8Main.java` |
| 9. 10-12 session, Task 1: class `Student` with encapsulation and both constructors | `task9` | `Student.java`, `StudentMain.java` |
| 10. 10-12 session, Task 2: array program that prints the numbers divisible by 3 and 5 | `task10` | `NumberArray.java`, `Task10Main.java` |
| 11. 10-12 session, Task 3: method that returns the sum of array elements | `task11` | `ArraySum.java`, `Task11Main.java` |
| 12. 11-12 session, Task 1: method to find the 2nd largest number in an array | `task12` | `SecondLargest.java`, `Task12Main.java` |
| 13. 11-12 session, Task 2: method to find the 2nd smallest number in an array | `task13` | `SecondSmallest.java`, `Task13Main.java` |
| 14. 11-12 session, Task 3: class `Employee`, 5 employees sorted by salary and by age | `task14` | `Employee.java`, `EmployeeMain.java` |

Each task is its own package. The domain classes hold the fields, the
constructors, the getters and setters, the validation, the array methods, the
sample employees and the sorting, so all the work is in the class. The `...Main`
class only creates the Scanner, creates the object, calls its methods and closes
the Scanner.

## How to compile and run

From the repository root:

```
javac task4/*.java && java task4.Task4Main
javac task5/*.java && java task5.Task5Main
javac task6/*.java && java task6.Task6Main
javac task7/*.java && java task7.Task7Main
javac task8/*.java && java task8.Task8Main
javac task9/*.java && java task9.StudentMain
javac task10/*.java && java task10.Task10Main
javac task11/*.java && java task11.Task11Main
javac task12/*.java && java task12.Task12Main
javac task13/*.java && java task13.Task13Main
javac task14/*.java && java task14.EmployeeMain
```

The mains for tasks 5 to 13 ask for input, so type the values and press Enter.

## Output

### Task 4 - `java task4.Task4Main`

```
Before creating any object:
Objects created so far: 0

After creating 1 object:
Objects created so far: 1

After creating 3 objects:
Objects created so far: 3

Count read with getCount() = 3
```

### Task 5 - `java task5.Task5Main` (input typed: Hyundai Creta / Red / 1200000)

```
Car 1: created with the non-parameterized constructor
Enter car name: Enter car color: Enter car price:
Car 1 details:
Car name  : Hyundai Creta
Car color : Red
Car price : 1200000.0

Car 2: created with the parameterized constructor
Car 2 details:
Car name  : Hyundai i20
Car color : White
Car price : 850000.0

Car 2 after setPrice(825000.00):
Car name  : Hyundai i20
Car color : White
Car price : 825000.0

Reading one property with a getter: color = White
```

### Task 6 - `java task6.Task6Main` (input typed: Effective Java / Joshua Bloch / 3500)

```
Book 1: created with the non-parameterized constructor
Enter book title: Enter book author: Enter book price:
Book 1 details:
Book title  : Effective Java
Book author : Joshua Bloch
Book price  : 3500.0

Book 2: created with the parameterized constructor
Book 2 details:
Book title  : Let Us Java
Book author : Yashavant Kanetkar
Book price  : 425.0

Book 2 after setPrice(399.00):
Book title  : Let Us Java
Book author : Yashavant Kanetkar
Book price  : 399.0

Reading one property with a getter: author = Yashavant Kanetkar
```

### Task 7 (09-12 session, Task 1) - `java task7.Task7Main` (input typed: Effective Java / Joshua Bloch / 3500)

```
Book 1: created with the non-parameterized constructor
Enter book title: Enter book author: Enter book price:
Book 1 details:
Book title  : Effective Java
Book author : Joshua Bloch
Book price  : 3500.0

Book 2: created with the constructor that takes title and author
Book 2 details:
Book title  : Let Us Java
Book author : Yashavant Kanetkar
Book price  : 0.0

Book 3: created with the constructor that takes title, author and price
Book 3 details:
Book title  : Effective Java
Book author : Joshua Bloch
Book price  : 3500.0

Reading one property with a getter: title = Effective Java
```

### Task 8 (09-12 session, Task 2) - `java task8.Task8Main` (input typed: SBIN0001234 / 25000)

```
Account 1: created with the non-parameterized constructor
Enter account number: Enter balance:
Account 1 details:
Account number : SBIN0001234
Balance        : 25000.0

Account 2: created with the parameterized constructor
Account 2 details:
Account number : SBIN0001234
Balance        : 25000.0

Account 2 after setBalance(27500.00):
Account number : SBIN0001234
Balance        : 27500.0

Reading one property with a getter: balance = 27500.0
Account number cannot be null or empty.
Account 3: created with a blank account number
Account number : Not given
Balance        : 1000.0

Account number cannot be null or empty.
Balance cannot be negative.
Account 4: created with a null account number and a negative balance
Account number : Not given
Balance        : 0.0
```

### Task 9 (10-12 session, Task 1) - `java task9.StudentMain` (input typed: Rohit Sharma / 18 / Python)

```
Student 1: created with the non-parameterized constructor
Enter student name: Enter roll number: Enter course:
Student 1 details:
Student name : Rohit Sharma
Roll number  : 18
Course       : Python

Student 2: created with the parameterized constructor
Student 2 details:
Student name : Mandakini Manjal
Roll number  : 42
Course       : Java

Student 2 after setCourse(Core Java):
Student name : Mandakini Manjal
Roll number  : 42
Course       : Core Java

Reading one property with a getter: name = Mandakini Manjal
```

### Task 10 (10-12 session, Task 2) - `java task10.Task10Main` (input typed: 5 numbers - 15, 9, 30, 7, 45)

```
Array 1: created with the non-parameterized constructor
Enter how many numbers: Enter number 1: Enter number 2: Enter number 3: Enter number 4: Enter number 5:
Array 1 details:
Numbers: 15 9 30 7 45

Array 1 numbers divisible by 3 and 5:
Numbers divisible by 3 and 5: 15 30 45

Array 2: created with the parameterized constructor
Array 2 details:
Numbers: 15 9 10 30 45 7 60

Array 2 numbers divisible by 3 and 5:
Numbers divisible by 3 and 5: 15 30 45 60

Array 3: empty array
Numbers divisible by 3 and 5: none
```

### Task 11 (10-12 session, Task 3) - `java task11.Task11Main` (input typed: 4 numbers - 10, 20, 30, 40)

```
Array 1: created with the non-parameterized constructor
Enter how many numbers: Enter number 1: Enter number 2: Enter number 3: Enter number 4:
Array 1 details:
Numbers: 10 20 30 40

Sum of array 1 elements: sum = 100

Array 2: created with the parameterized constructor
Array 2 details:
Numbers: 5 15 25 40

Sum of array 2 elements: sum = 85

Array 3: empty array
Sum of array 3 elements: sum = 0
```

### Task 12 (11-12 session, Task 1) - `java task12.Task12Main` (input typed: 5 numbers - 34, 78, 12, 90, 45)

```
Array 1: created with the non-parameterized constructor
Enter how many numbers: Enter number 1: Enter number 2: Enter number 3: Enter number 4: Enter number 5:
Array 1 details:
Numbers: 34 78 12 90 45

Second largest: 78

Array 2: created with the parameterized constructor
Array 2 details:
Numbers: 45 12 45 88 3

Second largest: 45

Array 3: only one distinct number
Numbers: 7 7

Second largest: none, need at least two distinct numbers.

Array 4: empty array
Numbers: none

Second largest: none, need at least two distinct numbers.
```

### Task 13 (11-12 session, Task 2) - `java task13.Task13Main` (input typed: 5 numbers - 34, 78, 12, 90, 45)

```
Array 1: created with the non-parameterized constructor
Enter how many numbers: Enter number 1: Enter number 2: Enter number 3: Enter number 4: Enter number 5:
Array 1 details:
Numbers: 34 78 12 90 45

Second smallest: 34

Array 2: created with the parameterized constructor
Array 2 details:
Numbers: 45 12 45 88 3

Second smallest: 12

Array 3: only one distinct number
Numbers: 7 7

Second smallest: none, need at least two distinct numbers.

Array 4: empty array
Numbers: none

Second smallest: none, need at least two distinct numbers.
```

### Task 14 (11-12 session, Task 3) - `java task14.EmployeeMain`

```
5 employees:
Employee 1:
Employee name   : Rohan Kulkarni
Employee age    : 24
Employee salary : 32000.0

Employee 2:
Employee name   : Sneha Patil
Employee age    : 22
Employee salary : 45000.0

Employee 3:
Employee name   : Amit Joshi
Employee age    : 29
Employee salary : 28000.0

Employee 4:
Employee name   : Priya Deshmukh
Employee age    : 26
Employee salary : 52000.0

Employee 5:
Employee name   : Karan Shinde
Employee age    : 23
Employee salary : 45000.0

Sorted by salary, low to high:
Employee 1:
Employee name   : Amit Joshi
Employee age    : 29
Employee salary : 28000.0

Employee 2:
Employee name   : Rohan Kulkarni
Employee age    : 24
Employee salary : 32000.0

Employee 3:
Employee name   : Sneha Patil
Employee age    : 22
Employee salary : 45000.0

Employee 4:
Employee name   : Karan Shinde
Employee age    : 23
Employee salary : 45000.0

Employee 5:
Employee name   : Priya Deshmukh
Employee age    : 26
Employee salary : 52000.0

Sorted by age, high to low:
Employee 1:
Employee name   : Amit Joshi
Employee age    : 29
Employee salary : 28000.0

Employee 2:
Employee name   : Priya Deshmukh
Employee age    : 26
Employee salary : 52000.0

Employee 3:
Employee name   : Rohan Kulkarni
Employee age    : 24
Employee salary : 32000.0

Employee 4:
Employee name   : Karan Shinde
Employee age    : 23
Employee salary : 45000.0

Employee 5:
Employee name   : Sneha Patil
Employee age    : 22
Employee salary : 45000.0
```
