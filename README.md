# DCIT 201 – Java Object-Oriented Programming Assignment 1

**Student Name:** Gerrard Noah  
**Student ID:** 22445044  
**Course:** DCIT 201  
**GitHub Repository:** https://github.com/iamgan7-spec/dcit201-assignment1-java-22445044

---

## Question 1 – Encapsulation (MoMoWallet)

### How to Run

Open the terminal in the repository's root directory and execute:

```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

### Program Output

Paste the actual output from running `WalletTest` here.

### Answers to the README Questions

Encapsulation protects an object's internal data by restricting direct access to its fields. The `MoMoWallet` class uses private fields and public methods to control how its balance and PIN are accessed.

I did not provide a public `setBalance()` method because it could allow users to change their wallet balance directly without following the proper deposit and withdrawal procedures. Similarly, exposing the PIN through a getter would create a security risk.

Making the balance public would also be dangerous because external code could modify it without validation, potentially resulting in incorrect transactions.

---

## Question 2 – Inheritance (Vehicle)

### How to Run

From the repository's root directory:

```bash
cd q2-inheritance
javac *.java
java VehicleTest
```

### Program Output

Paste the actual output from running `VehicleTest` here.

### Answers to the README Questions

Inheritance allows a class to acquire properties and methods from another class. In this assignment, `Trotro`, `Taxi`, and `IntercityBus` inherit from the `Vehicle` class, while `VipBus` extends `IntercityBus`.

This reduces code duplication and allows related vehicle classes to share common attributes and behaviours.

The `final` keyword prevents a method from being overridden in a subclass. Attempting to override a final method causes a compilation error because Java does not allow subclasses to change that method's implementation.

---

## Question 3 – Polymorphism (Employee)

### How to Run

From the repository's root directory:

```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Program Output

Paste the actual output from running `PayrollTest` here.

### Answers to the README Questions

Polymorphism allows objects of different classes to be treated through a common parent type.

Method overloading occurs when multiple methods have the same name but different parameter lists. It is resolved at compile time.

Method overriding occurs when a subclass provides its own implementation of a method inherited from its parent class. It is resolved at runtime.

Using an `Employee[]` array allows objects of different employee subclasses, such as `HourlyEmployee`, `CommissionEmployee`, and `Intern`, to be stored together. When an overridden method is called, Java executes the implementation belonging to the actual object.

---

## Question 4 – Abstraction (Notification)

### How to Run

From the repository's root directory:

```bash
cd q4-abstraction
javac *.java
java NotificationTest
```

### Program Output

Paste the actual output from running `NotificationTest` here.

### Answers to the README Questions

Abstraction hides implementation details and exposes only the essential operations required by the user.

The `Notification` abstract class defines a common structure for different notification types. The `SmsNotification`, `EmailNotification`, and `PushNotification` classes provide their own implementations.

An abstract class cannot be instantiated directly because it may contain abstract methods that have no implementation. A concrete subclass must implement the required abstract methods before its objects can be created.

An abstract class can contain both abstract and implemented methods, fields, and constructors. An interface primarily defines a contract that implementing classes must follow. A class can also implement multiple interfaces.

---

## AI Assistance Statement

AI assistance was used to support understanding of Java concepts, implementation, debugging, and README documentation. The code was reviewed and tested as part of the assignment process.