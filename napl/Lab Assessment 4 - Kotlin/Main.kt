
data class Course(
    val id: Int,
    val name: String,
    val category: String,
    val fee: Double,
    val instructor: String?,
    val availableSeats: Int?
)

// Extension Function 1
fun Course.isAvailable(): Boolean {
    return (availableSeats ?: 0) > 0
}

// Extension Function 2
fun Course.displayDetails(): String {
    return """
        Course ID: $id
        Course Name: $name
        Category: $category
        Fee: Rs. $fee
        Instructor: ${instructor ?: "Not Assigned"}
        Available Seats: ${availableSeats ?: 0}
    """.trimIndent()
}

// Course Catalogue DSL
class CourseCatalog {
    val courses = mutableListOf<Course>()

    fun course(
        id: Int,
        name: String,
        category: String,
        fee: Double,
        instructor: String?,
        availableSeats: Int?
    ) {
        courses.add(
            Course(id, name, category, fee, instructor, availableSeats)
        )
    }
}

// DSL Builder Function
fun courseCatalog(block: CourseCatalog.() -> Unit): CourseCatalog {
    return CourseCatalog().apply(block)
}

// DSL Report Generation Extension
fun CourseCatalog.generateReport(): String {
    return buildString {
        appendLine("====================================")
        appendLine("       COURSE CATALOG REPORT")
        appendLine("====================================")
        appendLine("Total Courses: ${courses.size}")
        appendLine("Available Courses: ${courses.count { it.isAvailable() }}")
        appendLine("Unavailable Courses: ${courses.count { !it.isAvailable() }}")
        appendLine("Total Course Fees: Rs. ${courses.sumOf { it.fee }}")
        appendLine("Course Categories: ${courses.map { it.category }.distinct()}")
        appendLine("====================================")
    }
}

fun main() {

    println("====================================")
    println("   COURSE REGISTRATION SYSTEM")
    println("====================================")

    // Creating Courses Using DSL
    val catalog = courseCatalog {

        course(
            1, "Kotlin Programming", "Programming",
            2500.0, "Rahul Sharma", 10
        )

        course(
            2, "Python Programming", "Programming",
            3000.0, "Anita Verma", 5
        )

        course(
            3, "Data Analytics", "Analytics",
            3500.0, "Neha Singh", 8
        )

        course(
            4, "Machine Learning", "Data Science",
            4000.0, null, 0
        )

        course(
            5, "Web Development", "Development",
            2800.0, "Amit Kumar", null
        )
    }

    val courses = catalog.courses

    // Display All Courses
    println("\n--- ALL COURSES ---")

    courses.forEach {
        println(it.displayDetails())
        println("--------------------")
    }

    // MAP
    println("\n--- MAP: COURSE NAMES ---")

    val courseNames = courses.map { it.name }
    println(courseNames)

    // FILTER
    println("\n--- FILTER: AVAILABLE COURSES ---")

    val availableCourses = courses.filter {
        it.isAvailable()
    }

    availableCourses.forEach {
        println(it.name)
    }

    // REDUCE
    println("\n--- REDUCE: TOTAL COURSE FEES ---")

    val totalFees = courses
        .map { it.fee }
        .reduce { total, fee -> total + fee }

    println("Total Fees: Rs. $totalFees")

    // GROUP BY
    println("\n--- GROUP BY: COURSES BY CATEGORY ---")

    val groupedCourses = courses.groupBy { it.category }

    groupedCourses.forEach { (category, courseList) ->
        println("$category: ${courseList.map { it.name }}")
    }

    // EXTENSION FUNCTIONS
    println("\n--- EXTENSION FUNCTIONS ---")

    courses.forEach {
        println("${it.name} -> Available: ${it.isAvailable()}")
    }

    // COURSE DETAILS
    println("\n--- COURSE DETAILS USING EXTENSION ---")
    println(courses[0].displayDetails())

    // DSL GENERATED REPORT
    println("\n--- DSL GENERATED REPORT ---")
    println(catalog.generateReport())

    println("====================================")
    println("       PROGRAM COMPLETED")
    println("====================================")
}
