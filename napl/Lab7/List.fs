
module HigherOrderFunctions

// Two input lists
let list1 = [1; 2; 3; 4; 5]
let list2 = [2; 4; 6; 8; 10]

// (1) List.map - Square each element
printfn "===== LIST.MAP ====="

let squares1 = List.map (fun x -> x * x) list1
let squares2 = List.map (fun x -> x * x) list2

printfn "Original List: %A" list1
printfn "Squared List: %A" squares1

printfn "Original List: %A" list2
printfn "Squared List: %A" squares2


// (2) List.filter - Select even numbers
printfn "\n===== LIST.FILTER ====="

let even1 = List.filter (fun x -> x % 2 = 0) list1
let even2 = List.filter (fun x -> x % 2 = 0) list2

printfn "Original List: %A" list1
printfn "Even Numbers: %A" even1

printfn "Original List: %A" list2
printfn "Even Numbers: %A" even2


// (3) List.fold - Calculate sum
printfn "\n===== LIST.FOLD ====="

let sum1 = List.fold (fun acc x -> acc + x) 0 list1
let sum2 = List.fold (fun acc x -> acc + x) 0 list2

printfn "List: %A | Sum: %d" list1 sum1
printfn "List: %A | Sum: %d" list2 sum2
