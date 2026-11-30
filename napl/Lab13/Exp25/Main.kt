
fun main() {

    // TASK 1: HELLO KOTLIN

    println("Hello Kotlin!!!")


    // TASK 2: EMPLOYEE BONUS CALCULATION

    println("\n--- EMPLOYEE BONUS CALCULATION ---")

    val deptCode = "IT"
    val experience = 6
    val salary = 50000.0

    // Calculate bonus using when expression
    val bonusPercentage = when {
        deptCode == "IT" && experience > 5 -> 20
        deptCode == "HR" && experience > 3 -> 15
        deptCode == "FINANCE" && experience > 4 -> 18
        else -> 10
    }

    val bonusAmount = salary * bonusPercentage / 100

    println("Department: $deptCode")
    println("Experience: $experience years")
    println("Basic Salary: Rs. $salary")
    println("Bonus Percentage: $bonusPercentage%")
    println("Bonus Amount: Rs. $bonusAmount")
    println("Total Salary: Rs. ${salary + bonusAmount}")


    // TASK 3: AVERAGE OF INDIVIDUAL DIGITS

    println("\n--- AVERAGE OF INDIVIDUAL DIGITS ---")

    print("Enter an integer: ")

    // Updated input statement (no deprecated warning)
    val number = readlnOrNull()?.toLongOrNull()

    if (number == null) {
        println("Invalid input! Please enter an integer.")
    } else {

        val digits = number.toString()
            .removePrefix("-")
            .map { it.digitToInt() }

        if (digits.isEmpty()) {
            println("No digits found.")
        } else {

            val sum = digits.reduce { total, digit ->
                total + digit
            }

            val average = sum.toDouble() / digits.size

            println("Digits: $digits")
            println("Sum of digits: $sum")
            println("Number of digits: ${digits.size}")
            println("Average of digits: $average")
        }
    }

    println("\n--- PROGRAM COMPLETED ---")
}
