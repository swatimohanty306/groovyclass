class Person {
   String name
    int age

    Person(String name, int age) {
        this.name = name
        this.age = age
    }

    void sayHello() {
        println "Hello, my name is $name and I am $age years old."
    }
}

// Creating an instance (object) of the Person class

// def person1 = new Person()
// person1.name = "Vinny"
// person1.age = 30
// person1.sayHello() // Output: Hello, my name is Vinny and I am 30 years old.

// def person2 = new Person()
// person2.name = "Alice"
// person2.age = 25
// person2.sayHello() // Output: Hello, my name is Alice and I am 25
def person1 = new Person("Vinny", 30)
person1.sayHello() // Output: Hello, my name is Vinny and I am

def person2 = new Person("Alice", 25)
person2.sayHello() // Output: Hello, my name is Alice and I am 25