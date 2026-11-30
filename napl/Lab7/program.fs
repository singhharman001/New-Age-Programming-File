
module AsyncWorkflows

open System

// Task 1: Simulate downloading data
let task1 = async {
    printfn "Task 1 started: Downloading data..."
    do! Async.Sleep(3000)
    printfn "Task 1 completed!"
    return "Data downloaded successfully"
}

// Task 2: Simulate processing data
let task2 = async {
    printfn "Task 2 started: Processing data..."
    do! Async.Sleep(2000)
    printfn "Task 2 completed!"
    return "Data processed successfully"
}

// Task 3: Simulate saving data
let task3 = async {
    printfn "Task 3 started: Saving data..."
    do! Async.Sleep(1000)
    printfn "Task 3 completed!"
    return "Data saved successfully"
}

// Execute all tasks concurrently
let mainWorkflow = async {
    printfn "Starting parallel execution...\n"

    let! results =
        [| task1; task2; task3 |]
        |> Async.Parallel

    printfn "\nAll tasks completed!"
    printfn "\nCollected Results:"

    results
    |> Array.iter (printfn "%s")
}

// Run the asynchronous workflow
Async.RunSynchronously mainWorkflow
