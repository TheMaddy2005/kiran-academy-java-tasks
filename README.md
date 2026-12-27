# Kiran Academy - Java Class Tasks (4, 5, 6)

Java 17 practice programs from my Kiran Academy class notes. Plain classes,
private fields, getters/setters, accept/show methods, constructors.

## Folders and files

| Task | Folder | Files |
|------|--------|-------|
| 4. Print the count of objects created of a class | `Task4` | `Counter.java`, `CounterMain.java` |
| 5. Class `Car` with encapsulation and both constructors | `Task5` | `Car.java`, `CarMain.java` |
| 6. Class `Book` with encapsulation and both constructors | `Task6` | `Book.java`, `BookMain.java` |

Task 4 keeps a `static int count` in `Counter`. The constructor adds 1 every time
an object is created, so the class always knows how many objects exist.

Task 5 and Task 6 follow the same pattern: private properties, a
non-parameterized constructor, a parameterized constructor, getters/setters,
an `accept()` method that reads the values from the keyboard, and a `show()`
method that prints them.

## How to compile and run

Each folder is a separate program. From the repository root:

```
javac Task4/*.java && java Task4.CounterMain
```

`CounterMain` and the other main classes are in the default package, so use:

```
cd Task4
javac *.java
java CounterMain
```

Do the same in `Task5` (`java CarMain`) and `Task6` (`java BookMain`).
`CarMain` and `BookMain` ask for input, so type the values and press Enter.

## Output

### Task 4 - `java CounterMain`

```
Before creating any object:
Objects created so far: 0

After creating 1 object:
Objects created so far: 1

After creating 3 objects:
Objects created so far: 3

Count read with getCount() = 3
```

### Task 5 - `java CarMain` (input typed: Hyundai Creta / Red / 1200000)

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

### Task 6 - `java BookMain` (input typed: Effective Java / Joshua Bloch / 3500)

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
