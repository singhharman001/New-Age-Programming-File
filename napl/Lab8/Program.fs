
module OOPDemo

open System

// Base class
[<AbstractClass>]
type Shape() =
    abstract member Area : unit -> float

// Derived class: Circle
type Circle(radius: float) =
    inherit Shape()

    override this.Area() =
        Math.PI * radius * radius

// Derived class: Rectangle
type Rectangle(length: float, width: float) =
    inherit Shape()

    override this.Area() =
        length * width


// Create objects
let circle = Circle(5.0)
let rectangle = Rectangle(10.0, 6.0)

// Display individual areas
printfn "===== OOP IN F# ====="

printfn "Circle Area: %.2f" (circle.Area())
printfn "Rectangle Area: %.2f" (rectangle.Area())

// Demonstrate polymorphism
printfn "\n===== POLYMORPHISM ====="

let shapes: Shape list =
    [ circle; rectangle ]

shapes
|> List.iter (fun shape ->
    printfn "Area: %.2f" (shape.Area())
)
