# Kiran Academy - Java Tasks and Practice Methods

The real class tasks are numbered 1 to 30 and the practice method exercises 1 to 15,
each in its own lowercase package, in the order of the class sessions.

## Tasks (1 to 30)

### Packages and files

| Task | Package / folder | Files |
|------|------------------|-------|
| 1. Print the count of objects created of a class | `task1` | `Counter.java`, `Task1Main.java` |
| 2. Class `Car` with encapsulation and both constructors | `task2` | `Car.java`, `Task2Main.java` |
| 3. Class `Book` with encapsulation and both constructors | `task3` | `Book.java`, `Task3Main.java` |
| 4. 09-12 session, Task 1: class `Book` with three constructors | `task4` | `Book.java`, `Task4Main.java` |
| 5. 09-12 session, Task 2: class `Account` with constructor validation | `task5` | `Account.java`, `Task5Main.java` |
| 6. 10-12 session, Task 1: class `Student` with encapsulation and both constructors | `task6` | `Student.java`, `StudentMain.java` |
| 7. 10-12 session, Task 2: array program that prints the numbers divisible by 3 and 5 | `task7` | `NumberArray.java`, `Task7Main.java` |
| 8. 10-12 session, Task 3: method that returns the sum of array elements | `task8` | `ArraySum.java`, `Task8Main.java` |
| 9. 11-12 session, Task 1: method to find the 2nd largest number in an array | `task9` | `SecondLargest.java`, `Task9Main.java` |
| 10. 11-12 session, Task 2: method to find the 2nd smallest number in an array | `task10` | `SecondSmallest.java`, `Task10Main.java` |
| 11. 11-12 session, Task 3: class `Employee`, 5 employees sorted by salary and by age | `task11` | `Employee.java`, `EmployeeMain.java` |
| 12. 14-12 session, Task 1: print the array from the k-th position | `task12` | `FromPosition.java`, `Task12Main.java` |
| 13. 14-12 session, Task 2: class `Netflix` with a 10-customer store, sorting and a menu | `task13` | `Netflix.java`, `NetflixManager.java`, `NetflixMain.java` |
| 14. 14-12 session, Task 3: reverse the elements of an array | `task14` | `ArrayReverse.java`, `Task14Main.java` |
| 15. 14-12 session, Task 4: multiplication of two 2D arrays | `task15` | `MatrixMultiply.java`, `Task15Main.java` |
| 16. 16-12 session, Task 1: convert a String into title case | `task16` | `TitleCase.java`, `Task16Main.java` |
| 17. 16-12 session, Task 2: reverse each word in a sentence | `task17` | `ReverseEachWord.java`, `Task17Main.java` |
| 18. 16-12 session, Task 3: reverse a sentence | `task18` | `ReverseSentence.java`, `Task18Main.java` |
| 19. 16-12 session, Task 4: remove the spaces from a String | `task19` | `RemoveSpaces.java`, `Task19Main.java` |
| 20. 16-12 session, Task 5: remove the special symbols from a String | `task20` | `RemoveSpecialSymbols.java`, `Task20Main.java` |
| 21. 17-12 session, Task 5: check whether a String is a pangram | `task21` | `Pangram.java`, `Task21Main.java` |
| 22. 18-12 session, Task 1: class `Metal` and its subclass `Gold` | `task22` | `Metal.java`, `Gold.java`, `MetalMain.java` |
| 23. 21-12 session, Task 1: class `Fuel` with the subclasses `Petrol` and `Diesel` | `task23` | `Fuel.java`, `Petrol.java`, `Diesel.java`, `FuelMain.java` |
| 24. 21-12 session, Task 2: `Vehicle` with `Car`, `Bike`, `Truck`, `AutoRikshaw` and their electric subclasses | `task24` | `Vehicle.java`, `Car.java`, `Bike.java`, `Truck.java`, `AutoRikshaw.java`, `ElectricCar.java`, `ElectricBike.java`, `ElectricAutoRikshaw.java`, `VehicleMain.java` |
| 25. 22-12 session, Task 1: class `Login` and class `Employee` that has a `Login` | `task25` | `Login.java`, `Employee.java`, `Task25Main.java` |
| 26. 22-12 session, Task 2: class `Lift` and class `Building` that has a `Lift` | `task26` | `Lift.java`, `Building.java`, `Task26Main.java` |
| 27. 22-12 session, Task 3: class `Laptop` and class `Employee` that has a `Laptop` | `task27` | `Laptop.java`, `Employee.java`, `Task27Main.java` |
| 28. 22-12 session, Task 4: class `Phone` with `CellPhone`, `SmartPhone` and `LandLinePhone` | `task28` | `Phone.java`, `CellPhone.java`, `SmartPhone.java`, `LandLinePhone.java`, `Task28Main.java` |
| 29. 23-12 session, Task 1: class `Phone` and class `Employee` that has a `Phone`, using `this` | `task29` | `Phone.java`, `Employee.java`, `Task29Main.java` |
| 30. 23-12 session, Task 2: `Fuel` (`Petrol`, `Diesel`, `CNG`) and `Vehicle` (`Car`, `Bike`, `Truck`, `AutoRikshaw`) that has a `Fuel` and a `Tyre` | `task30` | `Fuel.java`, `Petrol.java`, `Diesel.java`, `CNG.java`, `Tyre.java`, `Vehicle.java`, `Car.java`, `Bike.java`, `Truck.java`, `AutoRikshaw.java`, `Task30Main.java` |

Each one is its own package. The domain classes hold the fields, the constructors,
the getters and setters, the validation, the array and String methods, the sample
objects, the inheritance and has-a relationships, and the Netflix store with its menu,
so all the work is in the class. The `...Main` class only creates the Scanner, creates
the object, calls its methods and closes the Scanner.

### How to compile and run

From the repository root:

```
javac task1/*.java && java task1.Task1Main
javac task2/*.java && java task2.Task2Main
javac task3/*.java && java task3.Task3Main
javac task4/*.java && java task4.Task4Main
javac task5/*.java && java task5.Task5Main
javac task6/*.java && java task6.StudentMain
javac task7/*.java && java task7.Task7Main
javac task8/*.java && java task8.Task8Main
javac task9/*.java && java task9.Task9Main
javac task10/*.java && java task10.Task10Main
javac task11/*.java && java task11.EmployeeMain
javac task12/*.java && java task12.Task12Main
javac task13/*.java && java task13.NetflixMain
javac task14/*.java && java task14.Task14Main
javac task15/*.java && java task15.Task15Main
javac task16/*.java && java task16.Task16Main
javac task17/*.java && java task17.Task17Main
javac task18/*.java && java task18.Task18Main
javac task19/*.java && java task19.Task19Main
javac task20/*.java && java task20.Task20Main
javac task21/*.java && java task21.Task21Main
javac task22/*.java && java task22.MetalMain
javac task23/*.java && java task23.FuelMain
javac task24/*.java && java task24.VehicleMain
javac task25/*.java && java task25.Task25Main
javac task26/*.java && java task26.Task26Main
javac task27/*.java && java task27.Task27Main
javac task28/*.java && java task28.Task28Main
javac task29/*.java && java task29.Task29Main
javac task30/*.java && java task30.Task30Main
```

Almost every main asks for input, so type the values and press Enter.

### Output

### Task 1 - `java task1.Task1Main`

```
Before creating any object:
Objects created so far: 0

After creating 1 object:
Objects created so far: 1

After creating 3 objects:
Objects created so far: 3

Count read with getCount() = 3
```

### Task 2 - `java task2.Task2Main` (input typed: Hyundai Creta / Red / 1200000)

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

### Task 3 - `java task3.Task3Main` (input typed: Effective Java / Joshua Bloch / 3500)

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

### Task 4 (09-12 session, Task 1) - `java task4.Task4Main` (input typed: Effective Java / Joshua Bloch / 3500)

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

### Task 5 (09-12 session, Task 2) - `java task5.Task5Main` (input typed: SBIN0001234 / 25000)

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

### Task 6 (10-12 session, Task 1) - `java task6.StudentMain` (input typed: Rohit Sharma / 18 / Python)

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

### Task 7 (10-12 session, Task 2) - `java task7.Task7Main` (input typed: 5 numbers - 15, 9, 30, 7, 45)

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

### Task 8 (10-12 session, Task 3) - `java task8.Task8Main` (input typed: 4 numbers - 10, 20, 30, 40)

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

### Task 9 (11-12 session, Task 1) - `java task9.Task9Main` (input typed: 5 numbers - 34, 78, 12, 90, 45)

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

### Task 10 (11-12 session, Task 2) - `java task10.Task10Main` (input typed: 5 numbers - 34, 78, 12, 90, 45)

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

### Task 11 (11-12 session, Task 3) - `java task11.EmployeeMain`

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

### Task 12 (14-12 session, Task 1) - `java task12.Task12Main` (input typed: 5 numbers - 10, 20, 30, 40, 50)

```
Array 1: created with the non-parameterized constructor
Enter how many numbers: Enter number 1: Enter number 2: Enter number 3: Enter number 4: Enter number 5:
Array 1 details:
Numbers: 10 20 30 40 50

Array 1 printed from the 3rd position:
Array: 30 40 50 10 20

Array 2: created with the parameterized constructor
Array 2 details:
Numbers: 0 1 2 3 4 5 6

Array 2 printed from the 5th position:
Array: 4 5 6 0 1 2 3

Array 2 printed from the 1st position:
Array: 0 1 2 3 4 5 6

Array 2 printed from the 9th position:
Position 9 is out of range, enter 1 to 7.

Array 3: empty array
Array 3 printed from the 2nd position:
Array is empty.
```

### Task 13 (14-12 session, Task 2) - `java task13.NetflixMain` (menu choices fed: 1 x4, 5, 2, 2, 3, 4, 5, 6)

```
1. Add Customer
2. Search Customer
3. Update Customer
4. Delete Customer
5. Show All Customer
6. Exit

Enter your choice: Enter customer name: Enter plan: Enter subscription:
Customer added:
Customer name : Rohan Kulkarni
Plan          : Mobile
Subscription  : 149.0

Enter your choice: Enter customer name: Enter plan: Enter subscription:
Customer added:
Customer name : Sneha Patil
Plan          : Basic
Subscription  : 199.0

Enter your choice: Enter customer name: Enter plan: Enter subscription:
Customer added:
Customer name : Amit Joshi
Plan          : Standard
Subscription  : 499.0

Enter your choice: Enter customer name: Enter plan: Enter subscription:
Customer added:
Customer name : Priya Deshmukh
Plan          : Premium
Subscription  : 649.0

Enter your choice: All customers, sorted by subscription high to low:

Customer 1:
Customer name : Priya Deshmukh
Plan          : Premium
Subscription  : 649.0

Customer 2:
Customer name : Amit Joshi
Plan          : Standard
Subscription  : 499.0

Customer 3:
Customer name : Sneha Patil
Plan          : Basic
Subscription  : 199.0

Customer 4:
Customer name : Rohan Kulkarni
Plan          : Mobile
Subscription  : 149.0

Enter your choice: Enter customer name to search: Customer found:
Customer name : Amit Joshi
Plan          : Standard
Subscription  : 499.0

Enter your choice: Enter customer name to search: Customer not found: Karan Shinde

Enter your choice: Enter customer name to update: Current details:
Customer name : Sneha Patil
Plan          : Basic
Subscription  : 199.0

Enter customer name: Enter plan: Enter subscription:
Customer updated:
Customer name : Sneha Patil
Plan          : Standard
Subscription  : 549.0

Enter your choice: Enter customer name to delete: Customer deleted: Rohan Kulkarni

Enter your choice: All customers, sorted by subscription high to low:

Customer 1:
Customer name : Priya Deshmukh
Plan          : Premium
Subscription  : 649.0

Customer 2:
Customer name : Sneha Patil
Plan          : Standard
Subscription  : 549.0

Customer 3:
Customer name : Amit Joshi
Plan          : Standard
Subscription  : 499.0

Enter your choice: Bye.
```

### Task 14 (14-12 session, Task 3) - `java task14.Task14Main` (input typed: 5 numbers - 4, 5, 6, 7, 0)

```
Array 1: created with the non-parameterized constructor
Enter how many numbers: Enter number 1: Enter number 2: Enter number 3: Enter number 4: Enter number 5:
Array 1 before reverse:
Numbers: 4 5 6 7 0

Array 1 after reverse:
Numbers: 0 7 6 5 4

Array 2: created with the parameterized constructor
Array 2 before reverse:
Numbers: 4 5 6 7 0 1 2 3

Array 2 after reverse:
Numbers: 3 2 1 0 7 6 5 4

Array 3: empty array before reverse:
Numbers: none

Array 3: empty array after reverse:
Numbers: none
```

### Task 15 (14-12 session, Task 4) - `java task15.Task15Main` (input typed: 2 x 2 matrix A = 1, 2, 3, 4 and 2 x 2 matrix B = 5, 6, 7, 8)

```
Matrices 1: created with the non-parameterized constructor
Enter rows of matrix A: Enter columns of matrix A: Enter A[0][0]: Enter A[0][1]: Enter A[1][0]: Enter A[1][1]: Enter rows of matrix B: Enter columns of matrix B: Enter B[0][0]: Enter B[0][1]: Enter B[1][0]: Enter B[1][1]:
Matrices 1 details:
Matrix A:
1 2
3 4

Matrix B:
5 6
7 8

Product A x B:
19 22
43 50

Matrices 2: created with the parameterized constructor
Matrices 2 details:
Matrix A:
1 2 3
4 5 6

Matrix B:
7 8
9 10
11 12

Product A x B:
58 64
139 154

Matrices 3: sizes that do not match
Matrix A:
1 2 3
4 5 6

Matrix B:
7 8
9 10

These matrices cannot be multiplied: both matrices must be non-empty and columns of A must equal rows of B.

Matrices 4: empty matrices
These matrices cannot be multiplied: both matrices must be non-empty and columns of A must equal rows of B.
```

### Task 16 (16-12 session, Task 1) - `java task16.Task16Main` (input typed: java is easy)

```
String 1: created with the non-parameterized constructor
Enter a string:
String 1 details:
String: java is easy

String 1 in title case: Java Is Easy

String 2: created with the parameterized constructor
String 2 details:
String: ORANGE is A Fruit or a Color

String 2 in title case: Orange Is A Fruit Or A Color

String 3: empty string
String 3 in title case: none, the string is empty.
```

### Task 17 (16-12 session, Task 2) - `java task17.Task17Main` (input typed: Kiran Academy Java)

```
String 1: created with the non-parameterized constructor
Enter a string:
String 1 details:
String: Kiran Academy Java

String 1 with each word reversed: nariK ymedacA avaJ

String 2: created with the parameterized constructor
String 2 details:
String: Java is easy

String 2 with each word reversed: avaJ si ysae

String 3: a sentence with more than one space
String: Java  is   easy

String 3 with each word reversed: avaJ  si   ysae

String 4: empty string
String 4 with each word reversed: none, the string is empty.
```

### Task 18 (16-12 session, Task 3) - `java task18.Task18Main` (input typed: Kiran Academy Java)

```
String 1: created with the non-parameterized constructor
Enter a string:
String 1 details:
String: Kiran Academy Java

String 1 with the words reversed: Java Academy Kiran

String 2: created with the parameterized constructor
String 2 details:
String: Java is easy

String 2 with the words reversed: easy is Java

String 3: a sentence with more than one space
String: Java  is   easy

String 3 with the words reversed: easy is Java

String 4: empty string
String 4 with the words reversed: none, the string is empty.
```

### Task 19 (16-12 session, Task 4) - `java task19.Task19Main` (input typed: Java is easy)

```
String 1: created with the non-parameterized constructor
Enter a string:
String 1 details:
String: Java is easy

String 1 without spaces: Javaiseasy

String 2: created with the parameterized constructor
String 2 details:
String: Was It a car or a cat I saw

String 2 without spaces: WasItacaroracatIsaw

String 3: a string with no spaces
String: NoSpacesHere

String 3 without spaces: NoSpacesHere

String 4: empty string
String 4 without spaces: none, the string is empty.
```

### Task 20 (16-12 session, Task 5) - `java task20.Task20Main` (input typed: Java is easy!!!)

```
String 1: created with the non-parameterized constructor
Enter a string:
String 1 details:
String: Java is easy!!!

String 1 without special symbols: Java is easy

String 2: created with the parameterized constructor
String 2 details:
String: Was It a car, or a cat I saw?

String 2 without special symbols: Was It a car or a cat I saw

String 3: a string with symbols and digits
String: abc@123#xyz!

String 3 without special symbols: abc123xyz

String 4: empty string
String 4 without special symbols: none, the string is empty.
```

### Task 21 (17-12 session, Task 5) - `java task21.Task21Main` (input typed: Pack my box with five dozen liquor jugs.)

```
String 1: created with the non-parameterized constructor
Enter a string:
String 1 details:
String: Pack my box with five dozen liquor jugs.

String 1: pangram

String 2: created with the parameterized constructor
String 2 details:
String: The quick brown fox jumps over the lazy dog.

String 2: pangram

String 3: a sentence that is not a pangram
String: The quick brown fox jumps over the dog.

String 3: not a pangram

String 4: empty string
String 4: cannot check, the string is empty.
```

### Task 22 (18-12 session, Task 1) - `java task22.MetalMain` (input typed: Gold / 22 / 6250 / Chain / 12.5)

```
Gold 1: created with the non-parameterized constructor
Enter metal name: Enter purity: Enter rate per gram:
Enter jewellery type: Enter weight in grams:
Gold 1 details:
Metal name    : Gold
Purity        : 22.0
Rate per gram : 6250.0
Jewellery type : Chain
Weight in grams: 12.5

Gold 2: created with the parameterized constructor
Gold 2 details:
Metal name    : Gold
Purity        : 22.0
Rate per gram : 6250.0
Jewellery type : Chain
Weight in grams: 12.5

Metal 1: created with the parameterized constructor
Metal 1 details:
Metal name    : Gold
Purity        : 18.0
Rate per gram : 5100.0
```

### Task 23 (21-12 session, Task 1) - `java task23.FuelMain` (input typed: Petrol / 106.5 / Kiran Pump / 91)

```
Petrol 1: created with the non-parameterized constructor
Enter fuel name: Enter price per litre: Enter pump name: Enter octane rating:
Petrol 1 details:
Fuel name       : Petrol
Price per litre : 106.5
Pump name     : Kiran Pump
Octane rating : 91

Petrol 2: created with the parameterized constructor
Petrol 2 details:
Fuel name       : Petrol
Price per litre : 106.5
Pump name     : Kiran Pump
Octane rating : 91

Diesel 1: created with the parameterized constructor
Diesel 1 details:
Fuel name       : Diesel
Price per litre : 94.2
Pump name     : Kiran Pump
Litres filled : 25.0

Fuel 1: created with the parameterized constructor
Fuel 1 details:
Fuel name       : Petrol
Price per litre : 106.5
```

### Task 24 (21-12 session, Task 2) - `java task24.VehicleMain` (input typed: MH12AB1234 / Tata Nexon EV / 1500000 / 4 / Electric / 40.5 / 350)

```
ElectricCar 1: created with the non-parameterized constructor
Enter vehicle number: Enter brand: Enter price: Enter number of doors: Enter fuel type: Enter battery capacity in kWh: Enter range in km: ElectricCar 1 details:
Vehicle number : MH12AB1234
Brand          : Tata Nexon EV
Price          : 1500000.0
Number of doors: 4
Fuel type      : Electric
Battery kWh    : 40.5
Range in km    : 350.0
Car 1: created with the parameterized constructor
Car 1 details:
Vehicle number : MH12CD4321
Brand          : Hyundai i20
Price          : 850000.0
Number of doors: 4
Fuel type      : Petrol
Bike 1: created with the parameterized constructor
Bike 1 details:
Vehicle number : MH12EF5678
Brand          : Honda Shine
Price          : 95000.0
Engine cc      : 125
Truck 1: created with the parameterized constructor
Truck 1 details:
Vehicle number : MH12GH9012
Brand          : Tata 407
Price          : 1200000.0
Load capacity  : 2.5
AutoRikshaw 1: created with the parameterized constructor
AutoRikshaw 1 details:
Vehicle number : MH12JK3456
Brand          : Bajaj RE
Price          : 250000.0
Seating capacity: 3
ElectricBike 1: created with the parameterized constructor
ElectricBike 1 details:
Vehicle number : MH12LM7890
Brand          : Ola S1
Price          : 130000.0
Engine cc      : 0
Battery kWh    : 4.0
Range in km    : 130.0
ElectricAutoRikshaw 1: created with the parameterized constructor
ElectricAutoRikshaw 1 details:
Vehicle number : MH12NP2345
Brand          : Mahindra Treo
Price          : 320000.0
Seating capacity: 3
Battery kWh    : 7.4
Range in km    : 130.0
```

### Task 25 (22-12 session, Task 1) - `java task25.Task25Main` (input typed: 100 / Rohit Sharma / Testing / rohit / Test@123 / 2026-12-26)

```
Employee 1: created with the non-parameterized constructor, which creates its own Login
Enter employee id: Enter employee name: Enter department: Enter login user name: Enter login password: Enter last login date:
Employee 1 details:
Employee id   : 100
Employee name : Rohit Sharma
Department    : Testing
Employee has a login:
Login user name : rohit
Login password  : Test@123
Last login date : 2026-12-26
toString()    : Employee[id=100, name=Rohit Sharma, department=Testing, Login[userName=rohit, password=Test@123, lastLoginDate=2026-12-26]]

Employee 2: created with the parameterized constructor and a Login passed in
Employee 2 details:
Employee id   : 101
Employee name : Mandakini Manjal
Department    : Development
Employee has a login:
Login user name : mandakini
Login password  : Java@123
Last login date : 2026-12-27
toString()    : Employee[id=101, name=Mandakini Manjal, department=Development, Login[userName=mandakini, password=Java@123, lastLoginDate=2026-12-27]]
```

### Task 26 (22-12 session, Task 2) - `java task26.Task26Main` (input typed: Sunrise Apartments / 5 / 1 / 6 / 2)

```
Building 1: created with the non-parameterized constructor, which creates its own Lift
Enter building name: Enter number of floors: Enter lift number: Enter capacity in persons: Enter current floor:
Building 1 details:
Building name    : Sunrise Apartments
Number of floors : 5
Building has a lift:
Lift number       : 1
Capacity in persons: 6
Current floor     : 2
toString()       : Building[name=Sunrise Apartments, numberOfFloors=5, Lift[number=1, capacityInPersons=6, currentFloor=2]]

Building 2: created with the parameterized constructor and a Lift passed in
Building 2 details:
Building name    : Kiran Arcade
Number of floors : 7
Building has a lift:
Lift number       : 2
Capacity in persons: 8
Current floor     : 4
toString()       : Building[name=Kiran Arcade, numberOfFloors=7, Lift[number=2, capacityInPersons=8, currentFloor=4]]
```

### Task 27 (22-12 session, Task 3) - `java task27.Task27Main` (input typed: 101 / Rohit Sharma / HP / 8 / 45000)

```
Employee 1: created with the non-parameterized constructor, which creates its own Laptop
Enter employee id: Enter employee name: Enter laptop brand: Enter RAM in GB: Enter laptop price:
Employee 1 details:
Employee id   : 101
Employee name : Rohit Sharma
Employee has a laptop:
Laptop brand : HP
RAM in GB    : 8
Laptop price : 45000.0
toString()    : Employee[id=101, name=Rohit Sharma, Laptop[brand=HP, ramInGb=8, price=45000.0]]

Employee 2: created with the parameterized constructor and a Laptop passed in
Employee 2 details:
Employee id   : 102
Employee name : Mandakini Manjal
Employee has a laptop:
Laptop brand : Dell
RAM in GB    : 16
Laptop price : 62000.0
toString()    : Employee[id=102, name=Mandakini Manjal, Laptop[brand=Dell, ramInGb=16, price=62000.0]]
```

### Task 28 (22-12 session, Task 4) - `java task28.Task28Main` (input typed: 9876501234 / Nokia / 4G)

```
CellPhone 1: created with the non-parameterized constructor
Enter phone number: Enter brand: Enter network type:
CellPhone 1 details:
Phone number : 9876501234
Brand        : Nokia
Network type : 4G
toString()   : CellPhone[number=9876501234, brand=Nokia, networkType=4G]

SmartPhone 1: created with the parameterized constructor
SmartPhone 1 details:
Phone number : 9876543210
Brand        : Samsung
Operating system: Android
Screen inches   : 6.5
toString()      : SmartPhone[number=9876543210, brand=Samsung, operatingSystem=Android, screenSizeInInches=6.5]

LandLinePhone 1: created with the parameterized constructor
LandLinePhone 1 details:
Phone number : 02023456789
Brand        : Beetel
Extension    : 214
toString()   : LandLinePhone[number=02023456789, brand=Beetel, extensionNumber=214]

Phone 1: created with the parameterized constructor
Phone 1 details:
Phone number : 9876543210
Brand        : Samsung
```

### Task 29 (23-12 session, Task 1) - `java task29.Task29Main` (input typed: 104 / Rohit Sharma / 9876501234 / Nokia)

```
Employee 1: created with the non-parameterized constructor, which creates its own Phone
Enter employee id: Enter employee name: Enter phone number: Enter phone model:
Employee 1 details:
Employee id   : 104
Employee name : Rohit Sharma
Employee has a phone:
Phone number : 9876501234
Phone model  : Nokia
toString()    : Employee[id=104, name=Rohit Sharma, Phone[number=9876501234, model=Nokia]]

Employee 2: created with the parameterized constructor and a Phone passed in
Employee 2 details:
Employee id   : 103
Employee name : Mandakini Manjal
Employee has a phone:
Phone number : 9876543210
Phone model  : Realme
toString()    : Employee[id=103, name=Mandakini Manjal, Phone[number=9876543210, model=Realme]]
```

### Task 30 (23-12 session, Task 2) - `java task30.Task30Main` (input typed: MH12XY9876 / Maruti Swift / 800000 / Petrol / 106.5 / MRF / 15 / Tubeless / 4)

```
Car 1: created with the non-parameterized constructor, which creates its own Fuel and Tyre
Enter vehicle number: Enter brand: Enter price: Enter fuel name: Enter price per litre: Enter tyre brand: Enter tyre size in inches: Enter tyre type: Enter number of doors:
Car 1 details:
Vehicle number : MH12XY9876
Brand          : Maruti Swift
Price          : 800000.0
Vehicle has a fuel:
Fuel name       : Petrol
Price per litre : 106.5
Vehicle has a tyre:
Tyre brand      : MRF
Tyre size       : 15.0
Tyre type       : Tubeless
Number of doors: 4
toString()     : Car[number=MH12XY9876, brand=Maruti Swift, price=800000.0, Fuel[name=Petrol, pricePerLitre=106.5], Tyre[brand=MRF, sizeInInches=15.0, type=Tubeless], numberOfDoors=4]

Car 2: created with the parameterized constructor, a Petrol and a Tyre passed in
Car 2 details:
Vehicle number : MH12AB1234
Brand          : Tata Nexon
Price          : 1500000.0
Vehicle has a fuel:
Fuel name       : Petrol
Price per litre : 106.5
Octane rating   : 91
Vehicle has a tyre:
Tyre brand      : MRF
Tyre size       : 16.0
Tyre type       : Tubeless
Number of doors: 4
toString()     : Car[number=MH12AB1234, brand=Tata Nexon, price=1500000.0, Petrol[name=Petrol, pricePerLitre=106.5, octaneRating=91], Tyre[brand=MRF, sizeInInches=16.0, type=Tubeless], numberOfDoors=4]

Bike 1: created with the parameterized constructor, a CNG and a Tyre passed in
Bike 1 details:
Vehicle number : MH12EF5678
Brand          : Honda Shine
Price          : 95000.0
Vehicle has a fuel:
Fuel name       : CNG
Price per litre : 76.0
Cylinder in kg  : 5.0
Vehicle has a tyre:
Tyre brand      : CEAT
Tyre size       : 18.0
Tyre type       : Tubeless
Engine cc      : 125
toString()     : Bike[number=MH12EF5678, brand=Honda Shine, price=95000.0, CNG[name=CNG, pricePerLitre=76.0, cylinderCapacityInKg=5.0], Tyre[brand=CEAT, sizeInInches=18.0, type=Tubeless], engineCc=125]

Truck 1: created with the parameterized constructor, a Diesel and a Tyre passed in
Truck 1 details:
Vehicle number : MH12GH9012
Brand          : Tata 407
Price          : 1200000.0
Vehicle has a fuel:
Fuel name       : Diesel
Price per litre : 94.2
Pump name       : Kiran Pump
Vehicle has a tyre:
Tyre brand      : Apollo
Tyre size       : 20.0
Tyre type       : Tube
Load capacity  : 2.5
toString()     : Truck[number=MH12GH9012, brand=Tata 407, price=1200000.0, Diesel[name=Diesel, pricePerLitre=94.2, pumpName=Kiran Pump], Tyre[brand=Apollo, sizeInInches=20.0, type=Tube], loadCapacityInTons=2.5]

AutoRikshaw 1: created with the parameterized constructor, a CNG and a Tyre passed in
AutoRikshaw 1 details:
Vehicle number : MH12JK3456
Brand          : Bajaj RE
Price          : 250000.0
Vehicle has a fuel:
Fuel name       : CNG
Price per litre : 76.0
Cylinder in kg  : 3.0
Vehicle has a tyre:
Tyre brand      : MRF
Tyre size       : 12.0
Tyre type       : Tubeless
Seating capacity: 3
toString()     : AutoRikshaw[number=MH12JK3456, brand=Bajaj RE, price=250000.0, CNG[name=CNG, pricePerLitre=76.0, cylinderCapacityInKg=3.0], Tyre[brand=MRF, sizeInInches=12.0, type=Tubeless], seatingCapacity=3]
```

## Practice methods (1 to 15)

### Packages and files

| Practice | Package / folder | Files |
|------|------------------|-------|
| 1. 14-12 session, 1D array method 1: count the even and odd elements of an array | `practice1` | `EvenOddCount.java`, `Practice1Main.java` |
| 2. 14-12 session, 1D array method 2: copy one array into another array | `practice2` | `ArrayCopy.java`, `Practice2Main.java` |
| 3. 14-12 session, 1D array method 4: print the array from left to right | `practice3` | `LeftToRight.java`, `Practice3Main.java` |
| 4. 14-12 session, 1D array method 5: print the array from right to left | `practice4` | `RightToLeft.java`, `Practice4Main.java` |
| 5. 16-12 session, method exercise 1: print a String | `practice5` | `PrintString.java`, `Practice5Main.java` |
| 6. 16-12 session, method exercise 2: print the vowels of a String | `practice6` | `PrintVowels.java`, `Practice6Main.java` |
| 7. 16-12 session, method exercise 3: count the vowels of a String | `practice7` | `CountVowels.java`, `Practice7Main.java` |
| 8. 16-12 session, method exercise 4: print a String in reverse | `practice8` | `ReverseString.java`, `Practice8Main.java` |
| 9. 16-12 session, method exercise 5: count the spaces in a String | `practice9` | `CountSpaces.java`, `Practice9Main.java` |
| 10. 16-12 session, method exercise 6: convert a String into lower case | `practice10` | `LowerCase.java`, `Practice10Main.java` |
| 11. 16-12 session, method exercise 7: convert a String into upper case | `practice11` | `UpperCase.java`, `Practice11Main.java` |
| 12. 17-12 session, Task 1: count the total number of digits in a String | `practice12` | `CountDigits.java`, `Practice12Main.java` |
| 13. 17-12 session, Task 2: remove the digits from a String | `practice13` | `RemoveDigits.java`, `Practice13Main.java` |
| 14. 17-12 session, Task 3: check whether a String is a palindrome | `practice14` | `Palindrome.java`, `Practice14Main.java` |
| 15. 17-12 session, Task 4: check whether two Strings are anagrams | `practice15` | `Anagram.java`, `Practice15Main.java` |

Each one is its own package. The domain classes hold the fields, the constructors,
the getters and setters, the validation, the array and String methods, the sample
objects, the inheritance and has-a relationships, and the Netflix store with its menu,
so all the work is in the class. The `...Main` class only creates the Scanner, creates
the object, calls its methods and closes the Scanner.

### How to compile and run

From the repository root:

```
javac practice1/*.java && java practice1.Practice1Main
javac practice2/*.java && java practice2.Practice2Main
javac practice3/*.java && java practice3.Practice3Main
javac practice4/*.java && java practice4.Practice4Main
javac practice5/*.java && java practice5.Practice5Main
javac practice6/*.java && java practice6.Practice6Main
javac practice7/*.java && java practice7.Practice7Main
javac practice8/*.java && java practice8.Practice8Main
javac practice9/*.java && java practice9.Practice9Main
javac practice10/*.java && java practice10.Practice10Main
javac practice11/*.java && java practice11.Practice11Main
javac practice12/*.java && java practice12.Practice12Main
javac practice13/*.java && java practice13.Practice13Main
javac practice14/*.java && java practice14.Practice14Main
javac practice15/*.java && java practice15.Practice15Main
```

Almost every main asks for input, so type the values and press Enter.

### Output

### Practice 1 (14-12 session, 1D array method 1) - `java practice1.Practice1Main` (input typed: 5 numbers - 12, 7, 8, 15, 20)

```
Array 1: created with the non-parameterized constructor
Enter how many numbers: Enter number 1: Enter number 2: Enter number 3: Enter number 4: Enter number 5:
Array 1 details:
Numbers: 12 7 8 15 20

Array 1 even and odd count:
Even elements : 3
Odd elements  : 2

Array 2: created with the parameterized constructor
Array 2 details:
Numbers: 12 7 8 15 20 33

Array 2 even and odd count:
Even elements : 3
Odd elements  : 3

Array 3: empty array
Array 3 even and odd count:
Even elements : 0
Odd elements  : 0
```

### Practice 2 (14-12 session, 1D array method 2) - `java practice2.Practice2Main` (input typed: 5 numbers - 5, 4, 6, 3, 2)

```
Array 1: created with the non-parameterized constructor
Enter how many numbers: Enter number 1: Enter number 2: Enter number 3: Enter number 4: Enter number 5:
Array 1 details:
Numbers: 5 4 6 3 2

Array 1 copied into another array:
Original : 5 4 6 3 2
Copy     : 5 4 6 3 2
Same array object: false

Array 2: created with the parameterized constructor
Array 2 details:
Numbers: 5 4 6 3 2 0 1

Array 2 copied into another array:
Original : 5 4 6 3 2 0 1
Copy     : 5 4 6 3 2 0 1
Same array object: false

Array 3: empty array
Array 3 copied into another array:
Original : none
Copy     : none
Same array object: false
```

### Practice 3 (14-12 session, 1D array method 4) - `java practice3.Practice3Main` (input typed: 5 numbers - 5, 4, 6, 3, 2)

```
Array 1: created with the non-parameterized constructor
Enter how many numbers: Enter number 1: Enter number 2: Enter number 3: Enter number 4: Enter number 5:
Array 1 details:
Numbers: 5 4 6 3 2

Array 1 printed from left to right:
Array: 5 4 6 3 2

Array 2: created with the parameterized constructor
Array 2 details:
Numbers: 5 4 6 3 2 0 1

Array 2 printed from left to right:
Array: 5 4 6 3 2 0 1

Array 3: empty array
Array 3 printed from left to right:
Array: none
```

### Practice 4 (14-12 session, 1D array method 5) - `java practice4.Practice4Main` (input typed: 5 numbers - 5, 4, 6, 3, 2)

```
Array 1: created with the non-parameterized constructor
Enter how many numbers: Enter number 1: Enter number 2: Enter number 3: Enter number 4: Enter number 5:
Array 1 details:
Numbers: 5 4 6 3 2

Array 1 printed from right to left:
Array: 2 3 6 4 5

Array 2: created with the parameterized constructor
Array 2 details:
Numbers: 5 4 6 3 2 0 1

Array 2 printed from right to left:
Array: 1 0 2 3 6 4 5

Array 3: empty array
Array 3 printed from right to left:
Array: none
```

### Practice 5 (16-12 session, method exercise 1) - `java practice5.Practice5Main` (input typed: Hello Kiran Academy)

```
String 1: created with the non-parameterized constructor
Enter a string:
String 1 details:
String: Hello Kiran Academy

String 1 printed:
Hello Kiran Academy

String 2: created with the parameterized constructor
String 2 details:
String: Kiran Academy Java

String 2 printed:
Kiran Academy Java

String 3: empty string
String 3 printed:
none, the string is empty.
```

### Practice 6 (16-12 session, method exercise 2) - `java practice6.Practice6Main` (input typed: Kiran Academy)

```
String 1: created with the non-parameterized constructor
Enter a string:
String 1 details:
String: Kiran Academy

String 1 vowels: iaAae

String 2: created with the parameterized constructor
String 2 details:
String: Radha

String 2 vowels: aa

String 3: a string with no vowels
String: Rhythm

String 3 vowels: none, the string has no vowels.

String 4: empty string
String 4 vowels: none, the string is empty.
```

### Practice 7 (16-12 session, method exercise 3) - `java practice7.Practice7Main` (input typed: Kiran Academy)

```
String 1: created with the non-parameterized constructor
Enter a string:
String 1 details:
String: Kiran Academy

String 1 vowel count: 5

String 2: created with the parameterized constructor
String 2 details:
String: Java is a Object Oriented Programming Language!!!

String 2 vowel count: 17

String 3: a string with no vowels
String: Rhythm

String 3 vowel count: 0

String 4: empty string
String 4 vowel count: 0
```

### Practice 8 (16-12 session, method exercise 4) - `java practice8.Practice8Main` (input typed: Java is easy)

```
String 1: created with the non-parameterized constructor
Enter a string:
String 1 details:
String: Java is easy

String 1 in reverse: ysae si avaJ

String 2: created with the parameterized constructor
String 2 details:
String: Radha

String 2 in reverse: ahdaR

String 3: empty string
String 3 in reverse: none, the string is empty.
```

### Practice 9 (16-12 session, method exercise 5) - `java practice9.Practice9Main` (input typed: Java is easy)

```
String 1: created with the non-parameterized constructor
Enter a string:
String 1 details:
String: Java is easy

String 1 space count: 2

String 2: created with the parameterized constructor
String 2 details:
String: Was It a car or a cat I saw

String 2 space count: 8

String 3: a string with no spaces
String: NoSpacesHere

String 3 space count: 0

String 4: empty string
String 4 space count: 0
```

### Practice 10 (16-12 session, method exercise 6) - `java practice10.Practice10Main` (input typed: Orange is a Fruit)

```
String 1: created with the non-parameterized constructor
Enter a string:
String 1 details:
String: Orange is a Fruit

String 1 in lower case: orange is a fruit

String 2: created with the parameterized constructor
String 2 details:
String: ORANGE is A Fruit or a Color

String 2 in lower case: orange is a fruit or a color

String 3: empty string
String 3 in lower case: none, the string is empty.
```

### Practice 11 (16-12 session, method exercise 7) - `java practice11.Practice11Main` (input typed: Orange is a Fruit)

```
String 1: created with the non-parameterized constructor
Enter a string:
String 1 details:
String: Orange is a Fruit

String 1 in upper case: ORANGE IS A FRUIT

String 2: created with the parameterized constructor
String 2 details:
String: Orange is a Fruit

String 2 in upper case: ORANGE IS A FRUIT

String 3: empty string
String 3 in upper case: none, the string is empty.
```

### Practice 12 (17-12 session, method exercise 2) - `java practice12.Practice12Main` (input typed: Kiran 2026 batch 12)

```
String 1: created with the non-parameterized constructor
Enter a string:
String 1 details:
String: Kiran 2026 batch 12

String 1 digit count: 6

String 2: created with the parameterized constructor
String 2 details:
String: Order 2026 has 12 items

String 2 digit count: 6

String 3: a string with no digits
String: Was It a car or a cat I saw

String 3 digit count: 0

String 4: empty string
String 4 digit count: 0
```

### Practice 13 (17-12 session, method exercise 3) - `java practice13.Practice13Main` (input typed: abc123def456)

```
String 1: created with the non-parameterized constructor
Enter a string:
String 1 details:
String: abc123def456

String 1 without digits: abcdef

String 2: created with the parameterized constructor
String 2 details:
String: Java17isFun

String 2 without digits: JavaisFun

String 3: a string with no digits
String: NoDigitsHere

String 3 without digits: NoDigitsHere

String 4: empty string
String 4 without digits: none, the string is empty.
```

### Practice 14 (17-12 session, method exercise 6) - `java practice14.Practice14Main` (input typed: Malayalam)

```
String 1: created with the non-parameterized constructor
Enter a string:
String 1 details:
String: Malayalam

String 1: palindrome

String 2: created with the parameterized constructor
String 2 details:
String: level

String 2: palindrome

String 3: a sentence
String: Was it a car or a cat I saw?

String 3: palindrome

String 4: a word that is not a palindrome
String: Java

String 4: not a palindrome

String 5: empty string
String 5: cannot check, the string is empty.
```

### Practice 15 (17-12 session, method exercise 7) - `java practice15.Practice15Main` (input typed: Listen / Silent)

```
Pair 1: created with the non-parameterized constructor
Enter the first string: Enter the second string:
Pair 1 details:
First string  : Listen
Second string : Silent

Pair 1: anagram

Pair 2: created with the parameterized constructor
Pair 2 details:
First string  : The Morse Code
Second string : Here come dots

Pair 2: anagram

Pair 3: created with the parameterized constructor
Pair 3 details:
First string  : Statue of Liberty
Second string : Built to stay free

Pair 3: anagram

Pair 4: the notes spelling, Horse instead of Morse
First string  : The Horse Code
Second string : Here come dots

Pair 4: not an anagram

Pair 5: empty strings
Pair 5: cannot check, one of the strings is empty.
```
