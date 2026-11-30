package main

import "testing"

// Reset inventory before each test
func resetInventory() {
	inventory = []Item{}
}

// Test AddItem
func TestAddItem(t *testing.T) {
	resetInventory()

	item := Item{1, "Laptop", 5, 50000}

	err := AddItem(item)

	if err != nil {
		t.Errorf("AddItem failed: %v", err)
	}

	if len(inventory) != 1 {
		t.Errorf("Expected 1 item, got %d", len(inventory))
	}
}

// Test UpdateItem
func TestUpdateItem(t *testing.T) {
	resetInventory()

	AddItem(Item{1, "Laptop", 5, 50000})

	err := UpdateItem(1, 10, 45000)

	if err != nil {
		t.Fatalf("UpdateItem failed: %v", err)
	}

	if inventory[0].Quantity != 10 {
		t.Errorf("Expected quantity 10, got %d",
			inventory[0].Quantity)
	}
}

// Test RemoveItem
func TestRemoveItem(t *testing.T) {
	resetInventory()

	AddItem(Item{1, "Laptop", 5, 50000})

	err := RemoveItem(1)

	if err != nil {
		t.Fatalf("RemoveItem failed: %v", err)
	}

	if len(inventory) != 0 {
		t.Errorf("Expected empty inventory")
	}
}

// Test CalculateSummary
func TestCalculateSummary(t *testing.T) {
	items := []Item{
		{1, "Laptop", 2, 50000},
		{2, "Mouse", 5, 500},
	}

	result := CalculateSummary(items)

	expectedValue := 102500.0

	if result.TotalValue != expectedValue {
		t.Errorf("Expected value %.2f, got %.2f",
			expectedValue, result.TotalValue)
	}

	if result.ItemCount != 2 {
		t.Errorf("Expected 2 items, got %d",
			result.ItemCount)
	}
}
