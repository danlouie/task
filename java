//task2

public class Main {
    public static void main(String[] args) {
        byte zero = 0;
        short one = 1;
        int three = 3;
        float two = 2.0f;
        char H = 'H';
        char w = 'w';
        char r = 'r';
        char d = 'd';
        boolean bool = true;

        String output = "" + H + three + one + one + zero + " " +
                        w + zero + r + one + d + " " +
                        two + " " + bool;

        System.out.println(output);
    }
}


//task3

public class Task3 {
    public static void main(String[] args) {
        String a = "Wow";
        String b = a;
        String c = "Different";
        String d = "Wow!";

        boolean b1 = a == b;             // true (same reference)
        boolean b2 = d.equals(b + "!");  // true ("Wow!".equals("Wow!"))
        boolean b3 = !c.equals(a);       // true ("Different" != "Wow")

        if (b1 && b2 && b3) {
            System.out.println("Success!");
        }
    }
}

//task4

import java.util.Scanner;

public class PalindromeCheck {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        StringBuilder sb = new StringBuilder(input);
        String reversed = sb.reverse().toString();

        if (input.equals(reversed)) {
            System.out.println("The input string is a palindrome.");
        } else {
            System.out.println("The input string is not a palindrome.");
        }

        scanner.close();
    }
}


//task5

import java.util.Scanner;

public class LargestNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = scanner.nextInt();

        System.out.print("Enter second number: ");
        int num2 = scanner.nextInt();

        System.out.print("Enter third number: ");
        int num3 = scanner.nextInt();

        if (num1 == num2 && num2 == num3) {
            System.out.println("All numbers are equal");
        } else {
          
            int largest = num1;

            if (num2 > largest) {
                largest = num2;
            }
            if (num3 > largest) {
                largest = num3;
            }

            System.out.println("The largest number is: " + largest);
        }

        scanner.close();
    }
}

//task6

public class EvenNumbersUntil237 {
    public static void main(String[] args) {
        int[] numbers = {
            951, 402, 984, 651, 360, 69, 408, 319, 601, 485, 980, 507, 725, 547, 544,
            615, 83, 165, 141, 501, 263, 617, 865, 575, 219, 390, 984, 592, 236, 105, 942, 941,
            386, 462, 47, 418, 907, 344, 236, 375, 823, 566, 597, 978, 328, 615, 953, 345,
            399, 162, 758, 219, 918, 237, 412, 566, 826, 248, 866, 950, 626, 949, 687, 217,
            815, 67, 104, 58, 512, 24, 892, 894, 767, 553, 81, 379, 843, 831, 445, 742, 717,
            958, 609, 842, 451, 688, 753, 854, 685, 93, 857, 440, 380, 126, 721, 328, 753, 470, 743, 527
        };

        for (int num : numbers) {
            if (num == 237) {
                break; // stop loop once 237 is found
            }
            if (num % 2 == 0) {
                System.out.println(num);
            }
        }
    }
}


//task7

import java.util.Scanner;

public class ArithmeticOperations {

    public static int add(int a, int b) {
        return a + b;
    }

    public static int subtract(int a, int b) {
        return a - b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static double divide(int a, int b) {
        if (b == 0) {
            System.out.println("Error: Division by zero is not allowed.");
            return 0;
        }
        return (double) a / b;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = scanner.nextInt();

        System.out.print("Enter second number: ");
        int num2 = scanner.nextInt();

        int sum = add(num1, num2);
        int difference = subtract(num1, num2);
        int product = multiply(num1, num2);
        double quotient = divide(num1, num2);

        System.out.println("Addition: " + sum);
        System.out.println("Subtraction: " + difference);
        System.out.println("Multiplication: " + product);
        System.out.println("Division: " + quotient);

        scanner.close();
    }
}

//task8

public class VarArgsSum {

    public static int processNumbers(int... numbers) {
        int totalSum = 0;

        for (int num : numbers) {
            int cumulativeSum = 0;

            for (int i = 1; i <= num; i++) {
                cumulativeSum += i;
            }

            System.out.println("Cumulative sum for " + num + " = " + cumulativeSum);

            totalSum += num;
        }

        return totalSum;
    }

    public static void main(String[] args) {
        int result = processNumbers(4, 5, 10);

        System.out.println("Total sum of all parameters = " + result);
    }
}

//task9

import static java.lang.Math.*; 

public class Task9 {

    public static int add(int a, int b) {
        return addExact(a, b);  
    }

    public static int subtract(int a, int b) {
        return subtractExact(a, b);  
    }

    public static int multiply(int a, int b) {
        return multiplyExact(a, b); 
    }

    public static int divide(int a, int b) {
        if (b == 0) {
            System.out.println("Error: Division by zero!");
            return 0;
        }
        return floorDiv(a, b);  
    }

    public static void main(String[] args) {
        int x = 20, y = 6;

        System.out.println("Addition: " + add(x, y));
        System.out.println("Subtraction: " + subtract(x, y));
        System.out.println("Multiplication: " + multiply(x, y));
        System.out.println("Division: " + divide(x, y));
    }
}

//task10

class Student {
    private String firstName;
    private String lastName;

    public Student(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public void printFullName() {
        System.out.println(firstName + " " + lastName);
    }
}

public class Tasksheet10 {
    public static void main(String[] args) {
        Student[] students = new Student[] {
            new Student("Morgan", "Freeman"),
            new Student("Brad", "Pitt"),
            new Student("Kevin", "Spacey"),
        };

        for (Student s : students) {
            s.printFullName();
        }
    }
}

//task11

class Book {
    private String title;
    private String author;
    private int yearPublished;
    private double price;

    public Book(String title, String author, int yearPublished, double price) {
        this.title = title;
        this.author = author;
        this.yearPublished = yearPublished;
        this.price = price;
    }

    @Override
    public String toString() {
        return "Title: \"" + title + "\"\n" +
               "Author: \"" + author + "\"\n" +
               "Year Published: " + yearPublished + "\n" +
               "Price: $" + price;
    }
}

public class BookTest {
    public static void main(String[] args) {
        Book book1 = new Book("Java Programming", "John Smith", 2021, 39.99);
        Book book2 = new Book("Python Basics", "Jane Doe", 2020, 29.99);
        Book book3 = new Book("C++ Essentials", "Michael Johnson", 2019, 49.99);

        System.out.println("Book 1:\n" + book1 + "\n");
        System.out.println("Book 2:\n" + book2 + "\n");
        System.out.println("Book 3:\n" + book3 + "\n");
    }
}

//task12

class Point {
    private double x;
    private double y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void print() {
        System.out.println("(" + x + "," + y + ")");
    }

    public void scale() {
        this.x = this.x / 2;
        this.y = this.y / 2;
    }
}

public class Tasksheet124 {
    public static void main(String[] args) {
        Point p = new Point(32, 32);

        for (int i = 0; i < 5; i++) {
            p.scale();
            p.print();
        }
    }
}

//task13

class Vehicle:
    def __init__(self, make, model, year):
        self.make = make
        self.model = model
        self.year = year


class Car(Vehicle):
    def __init__(self, make, model, year, numberOfDoors):
        super().__init__(make, model, year)
        self.numberOfDoors = numberOfDoors

    def displayDetails(self):
        print("Car Details:")
        print(f"Make: {self.make}")
        print(f"Model: {self.model}")
        print(f"Year: {self.year}")
        print(f"Number of Doors: {self.numberOfDoors}")

myCar = Car("Toyota", "Camry", 2022, 4)

myCar.displayDetails()

//task14

abstract class abstractClass {
    abstract void abstractMethod();

    void concreteMethod() { // concrete methods are still allowed in abstract classes
        System.out.println("This is a concrete method.");
    }
}

class B extends abstractClass {
    void abstractMethod() {
        System.out.println("B's implementation of abstractMethod.");
    }
}

class C extends abstractClass {
    void abstractMethod() {
        System.out.println("C's implementation of abstractMethod.");
    }
}

public class Task14 {
    public static void main(String args[]) {
        B b = new B();
        b.abstractMethod();
        b.concreteMethod();

        C c = new C();
        c.abstractMethod();
        c.concreteMethod();
    }
}

//task15

interface Shape {
    double calculateArea();
    double calculatePerimeter();
}

abstract class AbstractShape implements Shape {
    String color;
    double length;
    double width;

    AbstractShape(String color, double length, double width) {
        this.color = color;
        this.length = length;
        this.width = width;
    }
}

class Circle extends AbstractShape {
    double radius;

    Circle(String color, double radius) {
        super(color, 0, 0); // length & width not needed for circle
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double calculatePerimeter() {
        return 2 * Math.PI * radius;
    }
}

class Rectangle extends AbstractShape {

    Rectangle(String color, double length, double width) {
        super(color, length, width);
    }

    @Override
    public double calculateArea() {
        return length * width;
    }

    @Override
    public double calculatePerimeter() {
        return 2 * (length + width);
    }
}

public class Main {
    public static void main(String[] args) {
        Circle circle = new Circle("Red", 5);
        System.out.println("Circle Color: " + circle.color);
        System.out.println("Circle Area: " + circle.calculateArea());
        System.out.println("Circle Perimeter: " + circle.calculatePerimeter());

        System.out.println();

        Rectangle rectangle = new Rectangle("Blue", 4, 6);
        System.out.println("Rectangle Color: " + rectangle.color);
        System.out.println("Rectangle Area: " + rectangle.calculateArea());
        System.out.println("Rectangle Perimeter: " + rectangle.calculatePerimeter());
    }
}

//task16

interface Animal {
    boolean feed(boolean timeToEat);
    void groom();
    void pet();
}

class Gorilla implements Animal {

    @Override
    public boolean feed(boolean timeToEat) {
        if (timeToEat) {
            System.out.println("Feeding the gorilla...");
            return true;
        } else {
            System.out.println("Not time to feed the gorilla yet.");
            return false;
        }
    }

    @Override
    public void groom() {
        System.out.println("Gorilla is grooming itself...");
    }

    @Override
    public void pet() {
        System.out.println("You try to pet the gorilla. Risky move!");
    }
}

public class Main {
    public static void main(String[] args) {
        Gorilla g = new Gorilla();

        g.feed(true);
        g.feed(false);

        g.groom();

        g.pet();
    }
}

