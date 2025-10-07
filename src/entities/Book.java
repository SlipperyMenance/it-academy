package entities;

import java.util.Objects;

public class Book extends Product {

    private String author;

    public Book (Integer id, String name, Double price, String author) {
        super(id, name, price, ProductType.BOOK);
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return Objects.equals(getId(),book.getId())
                && Objects.equals(getName(), book.getName())
                && Objects.equals(author, book.author);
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
                ", author=" + author +
                '}';
    }
}
