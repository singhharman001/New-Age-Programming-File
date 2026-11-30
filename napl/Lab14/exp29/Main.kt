
// Kotlin Practical Assignment - Exp 29
// Collections and Functional Transformations

// Student data class
data class Student(
    val id: Int,
    val name: String,
    val department: String,
    val percentage: Double
)

fun main() {

    println("========================================")
    println("   KOTLIN COLLECTION MANAGEMENT SYSTEM")
    println("========================================")

    // ------------------------------------
    // 1. LIST - READ ONLY AND MUTABLE
    // ------------------------------------

    println("\n--- LIST COLLECTION ---")

    // Read-only List
    val readOnlyList = listOf("Aman", "Riya", "Rahul", "Neha")

    println("Read-only List: $readOnlyList")
    println("Contains Riya: ${readOnlyList.contains("Riya")}")
    println("Element at index 1: ${readOnlyList[1]}")

    // Mutable List
    val mutableList = mutableListOf("Aman", "Riya", "Rahul")

    mutableList.add("Neha")
    println("After Adding: $mutableList")

    mutableList.remove("Riya")
    println("After Removing: $mutableList")
    println("Contains Aman: ${mutableList.contains("Aman")}")

    // ------------------------------------
    // 2. SET - READ ONLY AND MUTABLE
    // ------------------------------------

    println("\n--- SET COLLECTION ---")

    // Read-only Set
    val readOnlySet = setOf("Java", "Kotlin", "Python")

    println("Read-only Set: $readOnlySet")
    println("Contains Kotlin: ${readOnlySet.contains("Kotlin")}")

    // Mutable Set
    val mutableSet = mutableSetOf("Java", "Python")

    mutableSet.add("Kotlin")
    println("After Adding: $mutableSet")

    mutableSet.remove("Java")
    println("After Removing: $mutableSet")
    println("Contains Python: ${mutableSet.contains("Python")}")

    // ------------------------------------
    // 3. MAP - READ ONLY AND MUTABLE
    // ------------------------------------

    println("\n--- MAP COLLECTION ---")

    // Read-only Map
    val readOnlyMap = mapOf(
        1 to "Aman",
        2 to "Riya",
        3 to "Rahul"
    )

    println("Read-only Map: $readOnlyMap")
    println("Value for key 2: ${readOnlyMap[2]}")
    println("Contains key 1: ${readOnlyMap.containsKey(1)}")

    // Mutable Map
    val mutableMap = mutableMapOf(
        1 to "Aman",
        2 to "Riya"
    )

    mutableMap[3] = "Rahul"
    println("After Adding: $mutableMap")

    mutableMap.remove(2)
    println("After Removing: $mutableMap")
    println("Value for key 1: ${mutableMap[1]}")

    // ------------------------------------
    // 4. FUNCTIONAL TRANSFORMATIONS
    // ------------------------------------

    println("\n--- FUNCTIONAL TRANSFORMATIONS ---")

    val numbers = listOf(10, 20, 30, 40, 50)

    println("Original List: $numbers")

    // MAP - Multiply each number by 2
    val mappedNumbers = numbers.map { it * 2 }
    println("After MAP (x2): $mappedNumbers")

    // FILTER - Select numbers greater than 20
    val filteredNumbers = numbers.filter { it > 20 }
    println("After FILTER (>20): $filteredNumbers")

    // REDUCE - Calculate total sum
    val total = numbers.reduce { sum, number ->
        sum + number
    }

    println("After REDUCE (Sum): $total")

    // ------------------------------------
    // 5. SORTING STUDENT OBJECTS
    // ------------------------------------

    println("\n--- SORTING STUDENTS BY PERCENTAGE ---")

    val students = listOf(
        Student(1, "Aman", "CSE", 85.5),
        Student(2, "Riya", "IT", 92.0),
        Student(3, "Rahul", "CSE", 76.5),
        Student(4, "Neha", "ECE", 88.0),
        Student(5, "Priya", "IT", 95.0)
    )

    // Sort students by percentage in descending order
    val sortedStudents = students.sortedByDescending {
        it.percentage
    }

    sortedStudents.forEach {
        println("${it.name} - ${it.percentage}%")
    }

    // ------------------------------------
    // 6. GROUP BY DEPARTMENT
    // ------------------------------------

    println("\n--- GROUPING STUDENTS BY DEPARTMENT ---")

    val groupedStudents = students.groupBy {
        it.department
    }

    groupedStudents.forEach { (department, studentList) ->
        println("$department: ${studentList.map { it.name }}")
    }

    // ------------------------------------
    // PROGRAM COMPLETED
    // ------------------------------------

    println("\n========================================")
    println("          PROGRAM COMPLETED")
    println("========================================")
}