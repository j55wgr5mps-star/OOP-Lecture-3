Object-Oriented Programming | Lecture 3

Part 1. Comparison of class relationships

+--------------+-------------------------+-------------------------+--------------------------+
| Feature      | Inheritance             | Composition             | Aggregation              |
+--------------+-------------------------+-------------------------+--------------------------+
| Relationship | IS-A                    | HAS-A (owns)            | HAS-A (uses)             |
+--------------+-------------------------+-------------------------+--------------------------+
| Example      | A dog is an animal.     | A car owns its engine.  | A rental car has a       |
|              |                         |                         | driver.                  |
+--------------+-------------------------+-------------------------+--------------------------+
| Ownership    | Dog is a subtype of     | Each Car owns its own   | A RentalCar refers to an |
|              | Animal.                 | Engine.                 | independent Driver.      |
+--------------+-------------------------+-------------------------+--------------------------+
| Lifetime     | One Dog object includes | The engine belongs to   | The driver can exist     |
|              | the Animal state and    | one car for its         | before and after a       |
|              | behavior.               | lifetime.               | rental.                  |
+--------------+-------------------------+-------------------------+--------------------------+
| Java code    | Dog extends Animal and  | Car creates a private   | RentalCar receives a     |
|              | inherits eat().         | final Engine field.     | Driver through its       |
|              |                         |                         | constructor.             |
+--------------+-------------------------+-------------------------+--------------------------+
| When to use  | A specialized type can  | A part belongs to a     | An independent object    |
|              | stand in for a general  | single whole.           | can be reused or shared. |
|              | type.                   |                         |                          |
+--------------+-------------------------+-------------------------+--------------------------+

Part 2. Java examples

Inheritance.java   Dog calls eat() from Animal and adds its own bark() method.
Composition.java   Car starts the engine it creates internally.
Aggregation.java   Amina drives two rental cars using the same Driver object.

Both car examples use final fields. The keyword prevents reassignment.
Ownership depends on who controls the object and its lifetime.

Compile all examples from the repository folder with a JDK installed.

    javac Inheritance.java Composition.java Aggregation.java

Run each example separately. The expected output appears below each command.

    java Inheritance
    The dog is eating.
    The dog barks.

    java Composition
    The engine starts.

    java Aggregation
    Amina drives a Toyota.
    Amina drives a Kia.
