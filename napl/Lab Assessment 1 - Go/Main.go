package main

import (
	"errors"
	"fmt"
)

// Item structure
type Item struct {
	ID       int
	Name     string
	Quantity int
	Price    float64
}

// Inventory stores items using a slice
var inventory []Item

// Add a new item
func AddItem(item Item) error {
	if item.ID <= 0 || item.Name == "" ||
		item.Quantity < 0 || item.Price < 0 {
		return errors.New("invalid item details")
	}

	for _, existing := range inventory {
		if existing.ID == item.ID {
			return errors.New("item ID already exists")
		}
	}

	inventory = append(inventory, item)
	return nil
}

// Update an existing item
func UpdateItem(id int, quantity int, price float64) error {
	if quantity < 0 || price < 0 {
		return errors.New("invalid quantity or price")
	}

	for i, item := range inventory {
		if item.ID == id {
			inventory[i].Quantity = quantity
			inventory[i].Price = price
			return nil
		}
	}

	return errors.New("item not found")
}

// Remove an item
func RemoveItem(id int) error {
	for i, item := range inventory {
		if item.ID == id {
			inventory = append(
				inventory[:i],
				inventory[i+1:]...,
			)
			return nil
		}
	}

	return errors.New("item not found")
}

// Calculate inventory summary using goroutine and channel
type Summary struct {
	TotalValue float64
	ItemCount  int
}

func CalculateSummary(items []Item) Summary {
	ch := make(chan Summary)

	go func() {
		var total float64

		for _, item := range items {
			total += float64(item.Quantity) * item.Price
		}

		ch <- Summary{
			TotalValue: total,
			ItemCount:  len(items),
		}
	}()

	result := <-ch
	return result
}

// Display inventory
func DisplayInventory() {
	fmt.Println("\n----- INVENTORY DETAILS -----")

	for _, item := range inventory {
		fmt.Printf(
			"ID: %d | Name: %s | Quantity: %d | Price: %.2f\n",
			item.ID, item.Name, item.Quantity, item.Price,
		)
	}
}

// Main function
func main() {
	fmt.Println("INVENTORY MANAGEMENT SYSTEM")

	// Adding items
	fmt.Println("\nAdding Items:")

	err := AddItem(Item{1, "Laptop", 5, 50000})
	if err != nil {
		fmt.Println("Error:", err)
	} else {
		fmt.Println("Laptop added successfully")
	}

	err = AddItem(Item{2, "Mouse", 10, 500})
	if err != nil {
		fmt.Println("Error:", err)
	} else {
		fmt.Println("Mouse added successfully")
	}

	err = AddItem(Item{3, "Keyboard", 8, 1200})
	if err != nil {
		fmt.Println("Error:", err)
	} else {
		fmt.Println("Keyboard added successfully")
	}

	// Updating an item
	fmt.Println("\nUpdating Item:")
	err = UpdateItem(2, 15, 600)
	if err != nil {
		fmt.Println("Error:", err)
	} else {
		fmt.Println("Mouse updated successfully")
	}

	// Removing an item
	fmt.Println("\nRemoving Item:")
	err = RemoveItem(3)
	if err != nil {
		fmt.Println("Error:", err)
	} else {
		fmt.Println("Keyboard removed successfully")
	}

	// Display final inventory
	DisplayInventory()

	// Concurrent summary
	fmt.Println("\n----- INVENTORY SUMMARY -----")
	summary := CalculateSummary(inventory)

	fmt.Printf("Total Item Count: %d\n", summary.ItemCount)
	fmt.Printf("Total Inventory Value: Rs. %.2f\n",
		summary.TotalValue)
}
