
module PrimeCheck

// Recursive function to check prime number
let isPrime n =
    let rec check divisor =
        if divisor > n / divisor then
            true
        elif n % divisor = 0 then
            false
        else
            check (divisor + 1)

    if n < 2 then
        false
    else
        check 2

// Read input
printf "Enter an integer: "
let number = System.Console.ReadLine() |> int

// Check and display result
if isPrime number then
    printfn "%d is a Prime Number." number
else
    printfn "%d is not a Prime Number." number
