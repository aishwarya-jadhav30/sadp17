# Slip 17 — Shape Factory (Abstract Factory Pattern)

## Question
Write a Java Program to implement Abstract Factory Pattern for `Shape` interface.

## Design Pattern Used
- **Pattern Name:** Abstract Factory Pattern (Creational)
- **Intent:** Provide an interface for creating families of related or dependent objects (`Rectangle`/`Square` vs. `RoundedRectangle`/`RoundedSquare`) without specifying their concrete classes.
- **Why this pattern:** `FactoryProducer` selects either `ShapeFactory` (standard shapes) or `RoundedShapeFactory` (rounded shapes), both sharing the `AbstractFactory` contract.

## Participants
- **Abstract Product:** `Shape` (in `AbstractFactoryPatternDemo.java`)
- **Concrete Products:** `Rectangle`, `Square`, `RoundedRectangle`, `RoundedSquare`
- **Abstract Factory:** `AbstractFactory` (in `AbstractFactoryPatternDemo.java`)
- **Concrete Factories:** `ShapeFactory`, `RoundedShapeFactory`
- **Factory Producer & Client:** `FactoryProducer`, `AbstractFactoryPatternDemo`

## UML Class Diagram
```mermaid
classDiagram
    class AbstractFactory {
        <<abstract>>
        +getShape(String shapeType)* Shape
    }
    class ShapeFactory {
        +getShape(String shapeType) Shape
    }
    class RoundedShapeFactory {
        +getShape(String shapeType) Shape
    }
    class Shape {
        <<interface>>
        +draw() void
    }
    class FactoryProducer {
        +getFactory(boolean rounded)$ AbstractFactory
    }
    AbstractFactory <|-- ShapeFactory
    AbstractFactory <|-- RoundedShapeFactory
    Shape <|.. Rectangle
    Shape <|.. Square
    Shape <|.. RoundedRectangle
    Shape <|.. RoundedSquare
    FactoryProducer ..> AbstractFactory : returns
    ShapeFactory ..> Rectangle : creates
    RoundedShapeFactory ..> RoundedRectangle : creates
```

## How to Run
```bash
cd PracticalSlips/SADP_Java/Slip17
javac AbstractFactoryPatternDemo.java
java AbstractFactoryPatternDemo
```

## Verified Output
```text
=== Abstract Factory Pattern for Shape ===
Inside Rectangle::draw() method.
Inside Square::draw() method.
Inside RoundedRectangle::draw() method.
Inside RoundedSquare::draw() method.
```

## Viva Questions & Answers
1. **What is the difference between Factory Method and Abstract Factory?**
   Factory Method uses inheritance and creates one product via a subclass method; Abstract Factory uses object composition and creates entire families of related products.
2. **What is the role of `FactoryProducer`?**
   It acts as a factory-of-factories, returning the appropriate concrete `AbstractFactory` (`ShapeFactory` or `RoundedShapeFactory`) based on configuration.
3. **Which design principle does Abstract Factory enforce?**
   Dependency Inversion Principle — client code depends only on `AbstractFactory` and `Shape`, never on concrete classes.
4. **When should Abstract Factory be used?**
   When a system must work with multiple product families (e.g., Dark vs. Light UI themes, Normal vs. Rounded shapes) and enforce family consistency.
