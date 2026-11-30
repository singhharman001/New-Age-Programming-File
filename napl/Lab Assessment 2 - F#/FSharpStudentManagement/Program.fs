
open System
open Microsoft.Data.Sqlite

// 1. DOMAIN MODEL

type StudentStatus =
    | Active
    | Inactive

type Student = {
    Id: int
    Name: string
    Age: int
    Marks: float
    Status: StudentStatus
}

// Pattern matching for status
let statusToString status =
    match status with
    | Active -> "Active"
    | Inactive -> "Inactive"

// Database connection
let connectionString = "Data Source=students.db"

// 2. CREATE DATABASE TABLE

let createTable (conn: SqliteConnection) =
    async {
        use cmd = conn.CreateCommand()

        cmd.CommandText <-
            """CREATE TABLE IF NOT EXISTS Students (
                Id INTEGER PRIMARY KEY AUTOINCREMENT,
                Name TEXT NOT NULL,
                Age INTEGER NOT NULL,
                Marks REAL NOT NULL,
                Status TEXT NOT NULL
            )"""

        let! _ =
            cmd.ExecuteNonQueryAsync()
            |> Async.AwaitTask

        printfn "Database table created successfully!"
    }

// 3. CREATE - ADD STUDENT

let addStudent (conn: SqliteConnection) (s: Student) =
    async {
        if String.IsNullOrWhiteSpace(s.Name)
           || s.Age <= 0
           || s.Marks < 0.0
           || s.Marks > 100.0 then
            return 0
        else
            use cmd = conn.CreateCommand()

            cmd.CommandText <-
                """INSERT INTO Students
                   (Name, Age, Marks, Status)
                   VALUES (@name, @age, @marks, @status)"""

            cmd.Parameters.AddWithValue("@name", s.Name) |> ignore
            cmd.Parameters.AddWithValue("@age", s.Age) |> ignore
            cmd.Parameters.AddWithValue("@marks", s.Marks) |> ignore
            cmd.Parameters.AddWithValue(
                "@status", statusToString s.Status
            ) |> ignore

            let! result =
                cmd.ExecuteNonQueryAsync()
                |> Async.AwaitTask

            return result
    }

// 4. READ - GET ALL STUDENTS

let getStudents (conn: SqliteConnection) =
    async {
        use cmd = conn.CreateCommand()
        cmd.CommandText <- "SELECT * FROM Students ORDER BY Id"

        use! reader =
            cmd.ExecuteReaderAsync()
            |> Async.AwaitTask

        let students = ResizeArray<Student>()
        let mutable reading = true

        while reading do
            let! hasRow =
                reader.ReadAsync()
                |> Async.AwaitTask

            if hasRow then
                let status =
                    match reader.GetString(4) with
                    | "Active" -> Active
                    | _ -> Inactive

                students.Add({
                    Id = reader.GetInt32(0)
                    Name = reader.GetString(1)
                    Age = reader.GetInt32(2)
                    Marks = reader.GetDouble(3)
                    Status = status
                })
            else
                reading <- false

        return students |> Seq.toList
    }

// 5. UPDATE - MODIFY STUDENT

let updateStudent (conn: SqliteConnection) id marks =
    async {
        if marks < 0.0 || marks > 100.0 then
            return 0
        else
            use cmd = conn.CreateCommand()

            cmd.CommandText <-
                "UPDATE Students SET Marks=@marks WHERE Id=@id"

            cmd.Parameters.AddWithValue("@marks", marks) |> ignore
            cmd.Parameters.AddWithValue("@id", id) |> ignore

            let! result =
                cmd.ExecuteNonQueryAsync()
                |> Async.AwaitTask

            return result
    }

// 6. DELETE - REMOVE STUDENT

let deleteStudent (conn: SqliteConnection) id =
    async {
        use cmd = conn.CreateCommand()

        cmd.CommandText <- "DELETE FROM Students WHERE Id=@id"
        cmd.Parameters.AddWithValue("@id", id) |> ignore

        let! result =
            cmd.ExecuteNonQueryAsync()
            |> Async.AwaitTask

        return result
    }

// 7. HIGHER-ORDER FUNCTIONS

let processStudents (students: Student list) =

    // MAP: Convert names to uppercase
    let names =
        students
        |> List.map (fun s -> s.Name.ToUpper())

    printfn "\nStudent Names (MAP):"
    names |> List.iter (printfn "%s")

    // FILTER: Find students scoring 75 or above
    let toppers =
        students
        |> List.filter (fun s -> s.Marks >= 75.0)

    printfn "\nTop Students (FILTER):"

    toppers
    |> List.iter (fun s ->
        printfn "%s - %.1f marks" s.Name s.Marks
    )

    // PATTERN MATCHING
    printfn "\nStudent Status (PATTERN MATCHING):"

    students
    |> List.iter (fun s ->
        match s.Status with
        | Active -> printfn "%s is Active" s.Name
        | Inactive -> printfn "%s is Inactive" s.Name
    )

// 8. MAIN FUNCTION

[<EntryPoint>]
let main argv =

    async {
        use conn = new SqliteConnection(connectionString)

        do!
            conn.OpenAsync()
            |> Async.AwaitTask

        do! createTable conn

        // Add sample students
        let students = [
            { Id=0; Name="Aarav"; Age=20; Marks=85.0; Status=Active }
            { Id=0; Name="Diya"; Age=21; Marks=92.0; Status=Active }
            { Id=0; Name="Rohan"; Age=20; Marks=65.0; Status=Inactive }
        ]

        printfn "\n--- CREATE ---"

        for s in students do
            let! result = addStudent conn s
            printfn "%s added: %b" s.Name (result = 1)

        // Update first student
        printfn "\n--- UPDATE ---"

        let! updated = updateStudent conn 1 90.0
        printfn "Updated records: %d" updated

        // Delete third student
        printfn "\n--- DELETE ---"

        let! deleted = deleteStudent conn 3
        printfn "Deleted records: %d" deleted

        // Read records
        printfn "\n--- READ ---"

        let! records = getStudents conn

        records
        |> List.iter (fun s ->
            printfn
                "ID: %d | Name: %s | Age: %d | Marks: %.1f | Status: %s"
                s.Id s.Name s.Age s.Marks
                (statusToString s.Status)
        )

        // Process records
        processStudents records

        printfn "\nApplication completed successfully!"
    }
    |> Async.RunSynchronously

    0
