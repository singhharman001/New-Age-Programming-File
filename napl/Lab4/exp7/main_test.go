package main

import "testing"

// Test valid division
func TestDivide(t *testing.T) {
	result, err := Divide(10, 2)

	if err != nil {
		t.Errorf("Unexpected error: %v", err)
	}

	if result != 5 {
		t.Errorf("Expected 5, got %v", result)
	}
}

// Test division by zero
func TestDivideByZero(t *testing.T) {
	_, err := Divide(10, 0)

	if err == nil {
		t.Error("Expected division by zero error")
	}
}

// Test valid square root
func TestSquareRoot(t *testing.T) {
	result, err := SquareRoot(25)

	if err != nil {
		t.Errorf("Unexpected error: %v", err)
	}

	if result != 5 {
		t.Errorf("Expected 5, got %v", result)
	}
}

// Test negative square root
func TestNegativeSquareRoot(t *testing.T) {
	_, err := SquareRoot(-9)

	if err == nil {
		t.Error("Expected negative square root error")
	}
}

// Test empty input
func TestEmptyInput(t *testing.T) {
	err := ValidateInput("")

	if err == nil {
		t.Error("Expected empty input error")
	}
}

// Test valid input
func TestValidInput(t *testing.T) {
	err := ValidateInput("Hello Go")

	if err != nil {
		t.Errorf("Unexpected error: %v", err)
	}
}
