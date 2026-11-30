class Student(
    private val rollNo: Int,
    private var name: String,
    private var course: String,
    private var percentage: Double
) {

    // Function to accept/update student data
    fun updateStudentData() {
        println("\nEnter details for Roll No: $rollNo")

        print("Enter Name: ")
        name = readln()

        print("Enter Course: ")
        course = readln()

        print("Enter Percentage: ")
        percentage = readln().toDouble()
    }

    // Function to display student details
    fun displayDetails() {
        println("\n----- Student Details -----")
        println("Roll Number: $rollNo")
        println("Name: $name")
        println("Course: $course")
        println("Percentage: $percentage%")
    }
}

fun main() {

    println("===== EXPERIMENT 27: STUDENT CLASS =====")

    // Creating two Student objects
    val student1 = Student(101, "Harman", "CSE", 85.0)
    val student2 = Student(102, "Vanshika", "CSE", 90.0)

    // Updating and displaying first student
    student1.updateStudentData()
    student1.displayDetails()

    // Updating and displaying second student
    student2.updateStudentData()
    student2.displayDetails()

    println("\n===== EXPERIMENT 27 COMPLETED SUCCESSFULLY =====")
}