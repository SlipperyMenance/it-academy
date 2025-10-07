package entities;

import java.io.Serializable;

public abstract class Product implements Serializable {

    private Integer id;
    private String name;
    private Double price;
    private ProductType productType;

    public Product(Integer id, String name, Double price, ProductType book) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.productType = productType;
    }

    public Integer getId() {
        return this.id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return this.price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public ProductType getProductType() {
        return this.productType;
    }

    public void setProductType(ProductType productType) {
        this.productType = productType;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                '}';
    }


}
