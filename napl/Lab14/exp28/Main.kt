
// Kotlin Practical Assignment - Exp 28
// Null Safety: Nullable Types, Safe Calls and Elvis Operator

fun main() {

    println("========================================")
    println("       KOTLIN NULL SAFETY DEMO")
    println("========================================")

    // 1. Nullable and Non-Nullable Variables

    println("\n--- 1. NULLABLE AND NON-NULLABLE TYPES ---")

    // Non-nullable String
    var name: String = "Sarthak"

    // Nullable String
    var nullableName: String? = null

    println("Non-nullable String: $name")
    println("Nullable String: $nullableName")

    // Uncommenting the following line causes a compile-time error:
    // name = null

    println("Non-nullable variable cannot store null.")
    println("Nullable variable can store null.")

    // 2. Safe Call Operator (?.)

    println("\n--- 2. SAFE CALL OPERATOR ---")

    val studentName: String? = "Rahul"

    println("Student Name Length: ${studentName?.length}")

    val emptyName: String? = null

    println("Null Name Length: ${emptyName?.length}")

    // 3. Elvis Operator (?:)

    println("\n--- 3. ELVIS OPERATOR ---")

    val courseName: String? = null

    val result = courseName ?: "Kotlin Programming"

    println("Course Name: $result")

    val actualCourse: String? = "Data Analytics"

    val finalCourse = actualCourse ?: "Default Course"

    println("Actual Course: $finalCourse")

    // 4. Not-null Assertion Operator (!!)

    println("\n--- 4. NOT-NULL ASSERTION OPERATOR ---")

    val address: String? = null

    try {
        // Force unwrapping a null value
        val resultAddress = address!!
        println("Address: $resultAddress")

    } catch (e: NullPointerException) {
        println("Exception Caught: ${e::class.simpleName}")
        println("Message: Cannot force unwrap a null value.")
    }

    println("\nProgram continues after exception handling.")

    // Final Output

    println("\n========================================")
    println("          PROGRAM COMPLETED")
    println("========================================")
}
