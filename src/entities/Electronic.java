package entities;

import java.util.Objects;

public class Electronic extends Product {

    public String brand;

    public Electronic(Integer id, String name, Double price, String brand) {
        super(id, name, price, ProductType.ELECTRONIC);
        this.brand = brand;
    }

    public String getBrand() {
        return this.brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Electronic electr = (Electronic) o;
        return Objects.equals(getId(), electr.getId())
                && Objects.equals(getName(), electr.getName())
                && Objects.equals(brand, electr.brand);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "Electronic{" +
                "id=" + getId() +
                ", name='" + getName() + '\'' +
                ", price=" + getPrice() + '\'' +
                ", brand=" + brand +
                '}';
    }

}
