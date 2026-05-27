// class Person {
//    String name
//     int age

//     Person(String name, int age) {
//         this.name = name
//         this.age = age
//     }

//     void sayHello() {
//         println "Hello, my name is $name and I am $age years old."
//     }
// }

// // Creating an instance (object) of the Person class

// // def person1 = new Person()
// // person1.name = "Vinny"
// // person1.age = 30
// // person1.sayHello() // Output: Hello, my name is Vinny and I am 30 years old.

// // def person2 = new Person()
// // person2.name = "Alice"
// // person2.age = 25
// // person2.sayHello() // Output: Hello, my name is Alice and I am 25
// def person1 = new Person("Vinny", 30)
// person1.sayHello() // Output: Hello, my name is Vinny and I am

// def person2 = new Person("Alice", 25)
// person2.sayHello() // Output: Hello, my name is Alice and I am 25


// // Groovy Map Constructor
// def person3 = new Person(name: "Bob", age: 40)
// person3.sayHello() // Output: Hello, my name is Bob and I am 40


// class Developer {
//     String firstName
//     String lastName
//     int age
//     String City
//     List skills


//     Developer(
//         String firstName,
//         String lastName,
//         int age,
//         String City,
//         List skills
//     ) {
//         this.firstName = firstName
//         this.lastName = lastName
//         this.age = age
//         this.City = City
//         this.skills = skills
//     }
    
// }

// def dev = new Developer(
//     "John",
//     "Doe",
//     28,
//     "New York",
//     ["Java", "Groovy", "Python"]
// )
// // What are the problems with Traditional Constructors?
// // Hard to read
// // What does this mean?
// // new Developer("John", "Doe", 28, "New York", ["Java", "Groovy",
// //  "Python"])
// // Here you must remember 3 things : parameter order, parameter type, and parameter meaning
// // If you forget the order, you can easily mess up the data
// // If you forget the type, you can easily pass the wrong type of data
// // If you forget the meaning, you can easily pass the wrong data
// // This can lead to bugs and confusion, especially when you have many parameters or when the parameters

// //Problem 2 : Easy to make mistakes
// // If you have many parameters, it's easy to make a mistake and pass the wrong data in the wrong order
// // For example, if you accidentally swap the firstName and lastName parameters, you might end up with a Developer object that has the wrong name
// // new Developer("Doe", "orem", 28, "Chellapilli", ["Java", "Groovy", "Python"]


// // Problem 3 : Constructor explosion
// // If you have many parameters, you might need to create multiple constructors to handle different combinations of


// // The soltion is map constructor

// def dev2 = new Developer(
//     firstName: "Jane",
//     lastName: "Smith",
//     age: 32,
//     City: "San Francisco",
//     skills: ["JavaScript", "React", "Node.js"]
// )

// // Order doesn't matter
// def dev3 = new Developer(
//     lastName: "Smith",
//     City: "San Francisco",
//     firstName: "Jane",
//     age: 32,
    
//     skills: ["JavaScript", "React", "Node.js"]
// )


// Inheritance 
// Inheritance is a fundamental object-oriented programming concept that allows a new class (called a subclass or child class) to inherit properties and behaviors (fields and methods) from an existing class (called a superclass or parent class). This promotes code reusability and establishes a natural hierarchical relationship between classes.


//Inheritance is one of the most important concepts in object-oriented programming (OOP) and is used to create a new class that is a modified version of an existing class. The new class can add new properties and behaviors or override existing ones from the parent class.


// Inheritance means : A child class can inherit features from a parent class.

// class Animal {
//     String name

//     void eat() {
//         println "$name is eating."
//     }
    
//     void sleep() {
//         println "$name is sleeping."
//     }


// }

// class Dog extends Animal {
//     void bark() {
//         println "$name is barking."
//     }
// }

// def dog = new Dog(name: "Rocky")
// dog.eat() // Output: Buddy is eating.
// dog.sleep() // Output: Buddy is sleeping.
// dog.bark() // Output: Buddy is barking.
// // Method Overriding : Method overriding is when a child class replaces a method from the parent class with its own version.


// class Animal {
//     void sound(){
//         println "Animal makes a sound"
//     }
// }

// //Child class overrides Method
// class Dog extends Animal {
//     @Override
//     void sound(){
//         println "Dog barks"
//     }
// }

// def dog = new Dog()
// dog.sound() // Output: Dog barks

// class Employee {
//     void work() {
//         println "Employee is working."
//     }
// }

// class Developer extends Employee {
//     @Override
//     void work() {
//         println "Developer is writing code."
//     }
// }

// def dev = new Developer()
// dev.work() // Output: Developer is writing code.    


// Super with overriding
class Employee {
    void work() {
        println "Employee starts working."
    }
}

class Developer extends Employee {
    @Override
    void work() {
        super.work() // Call the parent class method
        println "Developer is writing code."
    }
}


