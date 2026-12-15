// Abstract Factory
abstract class AbstractFactory {
    public abstract Shape getShape(String shapeType);
}

// Factory Producer returning the requested AbstractFactory
class FactoryProducer {
    public static AbstractFactory getFactory(boolean rounded) {
        if (rounded) {
            return new RoundedShapeFactory();
        }
        return new ShapeFactory();
    }
}

// Concrete Product 1
class Rectangle implements Shape {
    @Override
    public void draw() {
        System.out.println("Inside Rectangle::draw() method.");
    }
}

// Concrete Product 3
class RoundedRectangle implements Shape {
    @Override
    public void draw() {
        System.out.println("Inside RoundedRectangle::draw() method.");
    }
}

// Concrete Factory 2 (Rounded Shapes)
class RoundedShapeFactory extends AbstractFactory {
    @Override
    public Shape getShape(String shapeType) {
        if ("RECTANGLE".equalsIgnoreCase(shapeType)) {
            return new RoundedRectangle();
        } else if ("SQUARE".equalsIgnoreCase(shapeType)) {
            return new RoundedSquare();
        }
        return null;
    }
}

// Concrete Product 4
class RoundedSquare implements Shape {
    @Override
    public void draw() {
        System.out.println("Inside RoundedSquare::draw() method.");
    }
}

// Abstract Product interface
interface Shape {
    void draw();
}

// Concrete Factory 1 (Normal Shapes)
class ShapeFactory extends AbstractFactory {
    @Override
    public Shape getShape(String shapeType) {
        if ("RECTANGLE".equalsIgnoreCase(shapeType)) {
            return new Rectangle();
        } else if ("SQUARE".equalsIgnoreCase(shapeType)) {
            return new Square();
        }
        return null;
    }
}

// Concrete Product 2
class Square implements Shape {
    @Override
    public void draw() {
        System.out.println("Inside Square::draw() method.");
    }
}

// Client / Demo class testing Abstract Factory Pattern for Shape
public class AbstractFactoryPatternDemo {
    public static void main(String[] args) {
        System.out.println("=== Abstract Factory Pattern for Shape ===");

        AbstractFactory shapeFactory = FactoryProducer.getFactory(false);
        Shape shape1 = shapeFactory.getShape("RECTANGLE");
        shape1.draw();
        Shape shape2 = shapeFactory.getShape("SQUARE");
        shape2.draw();

        AbstractFactory roundedFactory = FactoryProducer.getFactory(true);
        Shape shape3 = roundedFactory.getShape("RECTANGLE");
        shape3.draw();
        Shape shape4 = roundedFactory.getShape("SQUARE");
        shape4.draw();
    }
}
