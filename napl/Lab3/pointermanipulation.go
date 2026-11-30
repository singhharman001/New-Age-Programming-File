package main

import "fmt"

// Function that accepts a pointer and modifies the original variable
func modifyValue(num *int) {
	*num = *num + 10
}

type Student struct {
	Name  string
	Age   int
	Marks float32
}

func addDatainStructure(s *Student) {
	s.Name = "Rahul"
	s.Age = 20
	s.Marks = 85
}

func main() {
	// (1) Referencing and Dereferencing
	var x int = 20

	fmt.Println("Original value of x:", x)
	fmt.Println("Address of x using &:", &x)
	fmt.Println("Value at address using *:", *(&x))

	// (2) Passing a pointer to a function
	fmt.Println("\nBefore function call:", x)
	modifyValue(&x)
	fmt.Println("After function call:", x)

	// (3) Allocating a struct using new()
	studentPtr := new(Student)

	//fmt.Println(*studentPtr)

	fmt.Println("\nStudent details:")
	fmt.Println("Name:", studentPtr.Name)
	fmt.Println("Age:", studentPtr.Age)
	fmt.Println("Marks:", studentPtr.Marks)

	// Modifying a field through the pointer
	studentPtr.Age = 21
	fmt.Println("Modified Age:", studentPtr.Age)

	// Pass pointer to function
	addDatainStructure(studentPtr)

	fmt.Println("\nAfter addDatainStructure:")
	fmt.Println("Name:", studentPtr.Name)
	fmt.Println("Age:", studentPtr.Age)
	fmt.Println("Marks:", studentPtr.Marks)
}
