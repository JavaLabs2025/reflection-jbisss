package org.example;

import org.example.classes.*;
import org.example.generator.ComplexGenerator;
import org.example.generator.Generator;

public class GenerateExample {

    public static void main(String[] args) {
        generateByDefaultGenerator();
        generateByComplexGenerator();
    }

    private static void generateByDefaultGenerator() {
        var defaultGenerator = new Generator();
        try {
            System.out.println(defaultGenerator.generateValueOfType(Example.class));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    private static void generateByComplexGenerator() {
        var complexGenerator = new ComplexGenerator();
        try {
            System.out.println("------------------------------------");
            System.out.println("Example.class\n");
            Example exampleObj = (Example) complexGenerator.generateValueOfType(Example.class);
            System.out.println(exampleObj);
            System.out.println("------------------------------------");
            System.out.println("Product.class\n");
            Product product = (Product) complexGenerator.generateValueOfType(Product.class);
            System.out.println(product.getName());
            System.out.println(product.getPrice());
            System.out.println("------------------------------------");
            System.out.println("Triangle.class\n");
            Triangle triangle = (Triangle) complexGenerator.generateValueOfType(Triangle.class);
            System.out.println(triangle.getArea());
            System.out.println(triangle.getPerimeter());
            System.out.println("------------------------------------");
            System.out.println("Rectangle.class\n");
            Rectangle rectangle = (Rectangle) complexGenerator.generateValueOfType(Rectangle.class);
            System.out.println(rectangle.getArea());
            System.out.println(rectangle.getPerimeter());
            System.out.println("------------------------------------");
            System.out.println("Cart.class\n");
            Cart cart = (Cart) complexGenerator.generateValueOfType(Cart.class);
            System.out.println(cart.getItems());
            System.out.println("------------------------------------");
            System.out.println("BinaryTreeNode.class\n");
            BinaryTreeNode binaryTreeNode = (BinaryTreeNode) complexGenerator.generateValueOfType(BinaryTreeNode.class);
            System.out.println(binaryTreeNode.getData());
            System.out.println(binaryTreeNode.getLeft());
            System.out.println(binaryTreeNode.getRight());
            System.out.println("------------------------------------");
            System.out.println("Shape.class\n");
            Shape shapeObj = (Shape) complexGenerator.generateValueOfType(Shape.class);
            System.out.println(shapeObj.getPerimeter());
            System.out.println(shapeObj.getArea());
            System.out.println("------------------------------------");
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }
}