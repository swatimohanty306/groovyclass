class Person {
   String name
    int age

    void sayHello() {
        println "Hello, my name is $name and I am $age years old."
    }
}

// Creating an instance (object) of the Person class

def person1 = new Person()
person1.name = "Vinny"
person1.age = 30
person1.sayHello() // Output: Hello, my name is Vinny and I am 30 years old.