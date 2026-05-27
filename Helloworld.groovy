// println "Hello World! Welcome to Groovy programming."
// def numbers = [1, 2, 3, 4, 5]
// println numbers

// def sum = numbers.sum()
// println "The sum of the numbers is: $sum"

// def names = ["Alice", "Bob", "Charlie"]
// println names[1]
// println "Names: $names"

// def mixedList = [1, "Hello", 3.14, true]
// println mixedList

// //Empty list
// def emptyList = []
// println "Empty List: $emptyList"

// def list = [1,2,3]
// list.add(89)
// list.add(90)


// println list
// println list.size()
// println list.contains(2)
// println list.get(4) // accessing element at index 4


// //removing elements from list
// def list1 = [1, 2, 3, 4, 5]
// list1.remove(2) // removes the element at index 2 (which is 3)
// println list1

// Key words
//keywords are reserved words in groovy which have special meaning and cannot be used as identifiers (like variable names, function names, etc.)

//Core java keywords
// Data & Type related keywords
// byte, short, int, long, float, double, char, boolean, void
// Control flow keywords
// if, else, switch, case, default, for, while, do, break,
// continue, return
// Access Modifiers
// public, private, protected
// Class & Object related keywords
// class, interface, enum, extends, implements, new, this, super
// Exception handling keywords
// try, catch, finally, throw, throws
// Other keywords
// static, final, abstract, synchronized, volatile, transient, native, strictfp, assert, goto, const  


// assertions in groovy
// assert 1 + 1 == 2 // This will pass without any issue
// assert 1 + 1 == 3 // This will throw an AssertionError
// assert 1 + 1 == 2
// // println "Assertion passed successfully!"

// def x = 5
// assert x == 5

// assert 1 == 2
// not equal !=
// assert 1 != 2

// assert  1 == ((3 + 10) * 100 / 5 * 20)

// Where are assertions used?
// Commonly used in testing
// But you can use them anywhere in your code
// Helpful for:
// Debugging: Quickly check assumptions and catch errors early in development.
// Validating assumptions: Ensure that certain conditions hold true at specific points in your code.
// Documenting code: Serve as inline documentation to explain the expected behavior of your code.
// catching errors early: Identify issues before they cause more significant problems later in the execution of your program.

// println "Hello World! Welcome to Groovy programming."

//for loop : A for loop repeats code a fixed number of times or iterates through a range / list
// for (int i = 0; i < 5; i++) {
//     println "Iteration: $i"
// }

//Looping through a list
// def fruits = ["Apple", "Banana", "Cherry"]
// // for (fruit in fruits) {
// //     println "Fruit: $fruit"
// // }

// for(int i =0; i< fruits.size(); i++) {
//     println "Fruit: ${fruits[i]}"
// }


// Nested Loops in Groovy
//Nested loop is when you put one loop inside another loop.
// def fruits = ["Apple", "Banana", "Orange"]
// def colors = ["Red", "Yellow", "Green"]

// for(fruit in fruits) {
//     for(color in colors) {
//         println "$color $fruit"
//     }
// }

// for(i in 1..3) {
//     for(j in 1..2) {
//         println "Outer loop: $i, Inner loop: $j"
//     }
// }

// int age = 20

// if (age >= 18){
//     println "You are an adult."
// } else {
//     println "You are a minor."

// }

// Comparison operators
// ==, !=, >, <, >=, <=

// int temperature = 30
// if (temperature > 25) {
//     println "It's a hot day."
// } else if (temperature == 25) {
//     println "It's a warm day."
// } else {
//     println "It's a cool day."
// }

// int marks = 75
// if (marks >= 90) {
//     println "Grade: A"
// } else if (marks >= 80) {
//     println "Grade: B"
// } else if (marks >= 70) {
//     println "Grade: C"
// } else if (marks >= 60) {
//     println "Grade: D"
// } else {
//     println "Grade: F"
// }

//Logical operators
// && (AND), || (OR), ! (NOT)

// int age = 25
// boolean hasID = false
// if (age>=18 && hasID){
//     println "You can enter the club."
// } else {
//     println "You cannot enter the club."
// }

//While loop 
// A While loop repeats a block of code as long as a specified condition is true.


//While(condition){
//     // code to be executed
// }

// int count =1 
// while(count <= 5) {
//     println "Count: $count"
//     // count++
//     count = count + 1
// }

// Infinite loop
//if you forget to change the variable , loop never stops
//int x == 1
// int x = 1
// while (x <=5){
//     println x
// }

// for (int i = 1; i <= 5; i++) {
//     if (i == 3) {
//         continue 
//     }
//     println "Current number: $i"
// }

// Making decisions with if-else statements
// Repeat until condition becomes false  while loop
// Repeat fixed number of times for loop
//work with rows/coulms/tables nested loop

//Basic Row and column pattern

// for (int row =1; row <=3; row++){
//     for (int col =1; col <=4; col++){
//         println "Row: $row, Column: $col"
//     }
// }

// Priniting a Table
// for (int row =1; row <= 3; row++){
//     for (int col =1; col <=5; col++){
//         print "${col}" // \t is used to add a tab space between columns
//     }
//     println ()
// }

// Build a program that generates a band name based on user input.
// Your program should:
// Ask the user for the city they grew up in.
// Ask the user for the name of a pet.
// Combine the name of their city and pet to create a band name.
//display the band name to the user.

// println "Welcome to the Band Name Generator!"

// def city = System.console().readLine("Which city did you grow up in?")
// def pet = System.console().readLine("What is the name of your pet?")
// println "Your band name could be: ${city} ${pet}"
