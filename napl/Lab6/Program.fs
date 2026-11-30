module Lab6

printfn "Enter marks for four subjects:"

printf "Subject 1: "
let m1 = float (System.Console.ReadLine())

printf "Subject 2: "
let m2 = float (System.Console.ReadLine())

printf "Subject 3: "
let m3 = float (System.Console.ReadLine())

printf "Subject 4: "
let m4 = float (System.Console.ReadLine())

// Calculate percentage
let total = m1 + m2 + m3 + m4
let percentage = total / 4.0

// Determine division using pattern matching
let division =
    match percentage with
    | p when p >= 60.0 -> "First Division"
    | p when p >= 50.0 -> "Second Division"
    | p when p >= 40.0 -> "Third Division"
    | _ -> "Fail"

// Display results
printfn "\nTotal Marks: %.2f / 400.0" total
printfn "Percentage: %.2f%%" percentage
printfn "Division: %s" division
