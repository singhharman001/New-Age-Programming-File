
#r "nuget: MongoDB.Driver"

open MongoDB.Bson
open MongoDB.Driver

// Connect to MongoDB
let client = MongoClient("mongodb://localhost:27017")

let database = client.GetDatabase("StudentDB")

let collection =
    database.GetCollection<BsonDocument>("Students")

// Filter for student ID 1
let filter =
    Builders<BsonDocument>.Filter.Eq("_id", BsonInt32(1))

// Function to display records
let readStudents () =
    printfn "\nStudent Records:"

    let students =
        collection.Find(FilterDefinition<BsonDocument>.Empty).ToList()

    for student in students do
        printfn "%O" student

// Remove previous test record for repeatable execution
collection.DeleteOne(filter) |> ignore

// CREATE operation
printfn "===== CREATE OPERATION ====="

let student = BsonDocument()
student.Add("_id", BsonInt32(1))
student.Add("name", BsonString("Riya"))
student.Add("age", BsonInt32(20))

collection.InsertOne(student)

readStudents()

// READ operation
printfn "\n===== READ OPERATION ====="
readStudents()

// UPDATE operation
printfn "\n===== UPDATE OPERATION ====="

let update =
    Builders<BsonDocument>.Update
        .Set("name", BsonString("Riya Sharma"))
        .Set("age", BsonInt32(21))

collection.UpdateOne(filter, update) |> ignore

readStudents()

// DELETE operation
printfn "\n===== DELETE OPERATION ====="

collection.DeleteOne(filter) |> ignore

readStudents()

printfn "\nAll MongoDB CRUD operations completed!"
