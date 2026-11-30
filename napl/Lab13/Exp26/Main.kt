
// Kotlin Practical Assignment - Exp 26
// Function Declarations: Default, Named, Vararg and Higher-Order

// 1. Function with Default Parameters
fun displayStudent(
    name: String = "Sarthak",
    department: String = "CSE",
    semester: Int = 5
) {
    println("Student Name: $name")
    println("Department: $department")
    println("Semester: $semester")
}

// 3. Function with Vararg Parameters
fun printNumbers(vararg numbers: Int) {
    println("Numbers: ${numbers.joinToString(", ")}")
}

// 4. Higher-Order Function accepting a Lambda
fun calculate(
    numbers: List<Int>,
    operation: (Int) -> Int
): List<Int> {
    return numbers.map { operation(it) }
}

fun main() {

    println("====================================")
    println("   KOTLIN FUNCTION DEMONSTRATION")
    println("====================================")

    // 1. Calling function with default parameters

    println("\n--- DEFAULT PARAMETERS ---")

    println("\nCalling without arguments:")
    displayStudent()

    println("\nCalling with arguments:")
    displayStudent("Riya", "IT", 6)

    // 2. Calling function using named arguments

    println("\n--- NAMED ARGUMENTS ---")

    displayStudent(
        semester = 4,
        name = "Rahul",
        department = "ECE"
    )

    // 3. Vararg function

    println("\n--- VARARG FUNCTION ---")

    printNumbers(10, 20, 30, 40, 50)

    printNumbers(5, 15, 25)

    // 4. Higher-Order Function

    println("\n--- HIGHER-ORDER FUNCTION ---")

    val numbers = listOf(1, 2, 3, 4, 5)

    println("Original List: $numbers")

    // Lambda to calculate squares
    val squares = calculate(numbers) { it * it }

    println("Squares: $squares")

    // Lambda to double each number
    val doubled = calculate(numbers) { it * 2 }

    println("Doubled Numbers: $doubled")

    println("\n====================================")
    println("        PROGRAM COMPLETED")
    println("====================================")
}