package ua.opnu;
import java.lang.reflect.Method;

public class Main {

    public static void main(String[] args) {

        GenericTwoTuple<String, Integer> userAge =
                new GenericTwoTuple<>("Alex", 25);

        GenericTwoTuple<Double, Boolean> priceAvailable =
                new GenericTwoTuple<>(199.99, true);

        System.out.println("TwoTuple 1: " + userAge);
        System.out.println("TwoTuple 2: " + priceAvailable);


        GenericThreeTuple<String, Integer, Double> productData =
                new GenericThreeTuple<>("Laptop", 5, 1299.50);

        GenericThreeTuple<String, String, Integer> studentRecord =
                new GenericThreeTuple<>("Ivan Ivanov", "Math", 95);

        System.out.println("ThreeTuple 1: " + productData);
        System.out.println("ThreeTuple 2: " + studentRecord);

        System.out.println("Product name: " + productData.getFirst());
        System.out.println("Product stock: " + productData.getSecond());
        System.out.println("Product price: " + productData.third);
    }
}
