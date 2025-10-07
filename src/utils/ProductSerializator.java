package utils;

import entities.Product;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ProductSerializator {

    private static final String MARKET_PLACE_FILE = "MarketPlace/marketPlace.txt";

    public static void serializate(List<Product> productList) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(MARKET_PLACE_FILE))) {
            oos.writeObject(productList);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public static List<Product> deserializate() {
        List<Product> productList = new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(MARKET_PLACE_FILE))) {
            productList = (List<Product>) ois.readObject();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return productList;
    }
}
