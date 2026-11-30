package main

import (
	"fmt"

	"example.com/m/mathutil"
	"example.com/m/strop"
)

func main() {
	fmt.Println(mathutil.Add(5, 3))

	// Factorial
	var n int
	fmt.Print("Enter a number for factorial: ")
	fmt.Scan(&n)

	fmt.Println("Factorial:", factorial(n))

	// Power
	var base, exponent int
	fmt.Print("Enter base: ")
	fmt.Scan(&base)

	fmt.Print("Enter exponent: ")
	fmt.Scan(&exponent)

	fmt.Println("Power:", power(base, exponent))

	// String reversal
	var str string
	fmt.Print("Enter a string: ")
	fmt.Scan(&str)

	fmt.Println("Reversed:", strop.Reverse(str))

	// Count vowels
	fmt.Println("Number of vowels:", strop.CountVowels(str))
}
