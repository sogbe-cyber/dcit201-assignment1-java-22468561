# DCIT 201 Assignment 1

Name: Sogbe Christopher
Student ID: 22468561
Repository: https://github.com/sogbe-cyber/dcit201-assignment1-java-22468561

## How to run
Open a terminal in a question folder, run `javac *.java`, then:

- q1-encapsulation: `java WalletTest`
- q2-inheritance: `java VehicleTest`
- q3-polymorphism: `java PayrollTest`
- q4-abstraction: `java NotificationTest`

## AI statement
I used my knowledge and also some friends,. I wrote the code and draft explanations and helped me set up Java and Git and fix errors. I typed the code in and ran it.

## Question 1 answer
There is no setBalance() so money can only change through deposit, withdraw and transfer, which check the rules. There is no getPin() so no one can read the PIN. If balance were public, any code could set it to any amount, even a negative one.

## Question 2 answer
```
Vehicle
|-- Trotro
|-- Taxi
|-- IntercityBus
    |-- VipBus
```
```
PASTE Q2 ERRORTaxi.java:26: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
overridden method is final
1 error
```
getRegistrationNumber() is final in Vehicle, so a child class cannot override it.

## Question 3 answer

Compile-time polymorphism: the two calculateBonus methods are overloaded, so Java picks one while compiling.

Run-time polymorphism: calculatePay() and getRole() are overridden. Java checks the real object while running, so each employee prints its own role even though the array type is Employee[].

## Question 4 answer
```
NotificationTest.java:6: error: Notification is abstract; cannot be instantiated
1 error
```
Notification is abstract, so Java cannot create an object from it. It is an abstract class because all notifications share fields and the send() method. Schedulable is an interface because it only describes an ability that SMS and email have, but push does not.

## Output

### Question 1
```
PASTE Q1 OUTPUT
```
### Question 2
```
PASTE Q2 OUTPUT
```
### Question 3
```
PASTE Q3 OUTPUT
```
### Question 4
```
PASTE Q4 OUTPUT
```