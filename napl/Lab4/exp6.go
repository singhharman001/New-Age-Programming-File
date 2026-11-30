package main

import "fmt"

// Function to calculate squares
func square(ch chan string) {
	fmt.Println("Square Goroutine: Started")

	n := 5
	result := n * n

	fmt.Println("Square Goroutine: Completed")
	ch <- fmt.Sprintf("Square of %d = %d", n, result)
}

// Function to calculate cubes
func cube(ch chan string) {
	fmt.Println("Cube Goroutine: Started")

	n := 3
	result := n * n * n

	fmt.Println("Cube Goroutine: Completed")
	ch <- fmt.Sprintf("Cube of %d = %d", n, result)
}

// Function to calculate Fibonacci number
func fibonacci(ch chan string) {
	fmt.Println("Fibonacci Goroutine: Started")

	a, b := 0, 1
	n := 7

	for i := 0; i < n; i++ {
		a, b = b, a+b
	}

	fmt.Println("Fibonacci Goroutine: Completed")
	ch <- fmt.Sprintf("Fibonacci number at position %d = %d", n, a)
}

func main() {
	// Create a buffered channel
	ch := make(chan string, 3)

	fmt.Println("Main: Starting Goroutines")

	// Launch three goroutines concurrently
	go square(ch)
	go cube(ch)
	go fibonacci(ch)

	// Collect and print results
	fmt.Println("\nMain: Collecting Results")

	for i := 0; i < 3; i++ {
		result := <-ch
		fmt.Println(result)
	}

	fmt.Println("\nMain: All Goroutines Completed")
}
