
module StringProcessing

open System
open System.Text.RegularExpressions
open System.Numerics

// (1) Reverse a string and check palindrome
let reverseString (str: string) =
    str |> Seq.rev |> Seq.toArray |> String

let isPalindrome (str: string) =
    let reversed = reverseString str
    String.Equals(str, reversed, StringComparison.OrdinalIgnoreCase)


// (2) Transform a string using pattern matching
let transformString (str: string) =
    match str with
    | s when s.Length > 0 && s |> Seq.forall Char.IsLetter ->
        s.ToUpper()

    | s when s.Length > 0 && s |> Seq.forall Char.IsDigit ->
        (BigInteger.Parse(s) * 2I).ToString()

    | _ -> str


// (3) Validate email using Regex
let isValidEmail (email: string) =
    let pattern =
        @"^[A-Za-z0-9.!#$%&'*+/=?^_`{|}~-]+@[A-Za-z0-9-]+(\.[A-Za-z0-9-]+)+$"

    Regex.IsMatch(email, pattern)


// Display palindrome test cases
printfn "===== STRING REVERSAL AND PALINDROME ====="

let palindromeTests = ["madam"; "hello"; "level"]

palindromeTests
|> List.iter (fun s ->
    printfn "String: %s | Reverse: %s | Palindrome: %b"
        s (reverseString s) (isPalindrome s)
)


// Display string transformation test cases
printfn "\n===== STRING TRANSFORMATION ====="

let transformTests = ["hello"; "123"; "abc123"]

transformTests
|> List.iter (fun s ->
    printfn "Original: %s | Transformed: %s"
        s (transformString s)
)


// Display email validation test cases
printfn "\n===== EMAIL VALIDATION ====="

let emailTests =
    ["student@gmail.com";
     "abc.yahoo.com";
     "user123@outlook.com"]

emailTests
|> List.iter (fun email ->
    printfn "Email: %s | Valid: %b"
        email (isValidEmail email)
)
