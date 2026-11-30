
#r "nuget: Microsoft.Data.Sqlite, 10.0.0"

open Microsoft.Data.Sqlite

// Connect to SQLite database
let connection =
    new SqliteConnection("Data Source=students.db")

connection.Open()

// Execute SQL commands
let execute (sql: string) =
    use cmd = connection.CreateCommand()
    cmd.CommandText <- sql
    cmd.ExecuteNonQuery() |> ignore

// Display student records
let readStudents () =
    printfn "\nStudent Records:"

    use cmd = connection.CreateCommand()
    cmd.CommandText <- "SELECT * FROM Students"

    use reader = cmd.ExecuteReader()

    while reader.Read() do
        printfn "ID: %d, Name: %s, Age: %d"
            (reader.GetInt32(0))
            (reader.GetString(1))
            (reader.GetInt32(2))

// Create table
execute """
CREATE TABLE IF NOT EXISTS Students
(Id INTEGER PRIMARY KEY, Name TEXT, Age INTEGER)
"""

// Remove previous test record
execute "DELETE FROM Students WHERE Id = 1"

// CREATE
printfn "===== CREATE OPERATION ====="

execute """
INSERT INTO Students (Id, Name, Age)
VALUES (1, 'Riya', 20)
"""

readStudents()

// READ
printfn "\n===== READ OPERATION ====="
readStudents()

// UPDATE
printfn "\n===== UPDATE OPERATION ====="

execute """
UPDATE Students
SET Name = 'Riya Sharma', Age = 21
WHERE Id = 1
"""

readStudents()

// DELETE
printfn "\n===== DELETE OPERATION ====="

execute "DELETE FROM Students WHERE Id = 1"

readStudents()

connection.Close()

printfn "\nAll SQLite CRUD operations completed!"
