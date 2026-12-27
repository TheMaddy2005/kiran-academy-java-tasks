# Kiran Academy - Java Class Tasks (4, 5, 6)

## Packages and files

| Task | Package / folder | Files |
|------|------------------|-------|
| 4. Print the count of objects created of a class | `task4` | `Counter.java`, `Task4Main.java` |
| 5. Class `Car` with encapsulation and both constructors | `task5` | `Car.java`, `Task5Main.java` |
| 6. Class `Book` with encapsulation and both constructors | `task6` | `Book.java`, `Task6Main.java` |

Each task is its own package. `Counter`, `Car` and `Book` hold the fields, the
non-parameterized and the parameterized constructor, the getters and setters,
the static object counter (Task 4), and the `accept(Scanner)` and `show()`
methods, so all the work is in the class. The `...Main` class only creates the
Scanner, creates the object, calls its methods and closes the Scanner.

## How to compile and run

From the repository root:

```
javac task4/*.java && java task4.Task4Main
javac task5/*.java && java task5.Task5Main
javac task6/*.java && java task6.Task6Main
```

`Task5Main` and `Task6Main` ask for input, so type the values and press Enter.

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
