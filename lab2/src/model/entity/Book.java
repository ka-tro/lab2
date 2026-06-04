package model.entity;

import java.util.Objects;

public class Book {
    private Integer id;
    private String name;
    private String author;
    private String publishingHouse;
    private Integer pages;
    private Integer yearPublishing;

    public Book() {}

    public Book(String name, Integer id, String author, String publishingHouse, Integer pages, Integer yearPublishing) {
        this.name = name;
        this.id = id;
        this.author = author;
        this.publishingHouse = publishingHouse;
        this.pages = pages;
        this.yearPublishing = yearPublishing;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public String getPublishingHouse() { return publishingHouse; }
    public void setPublishingHouse(String publishingHouse) { this.publishingHouse = publishingHouse; }
    public Integer getPages() { return pages; }
    public void setPages(Integer pages) { this.pages = pages; }
    public Integer getYearPublishing() { return yearPublishing; }
    public void setYearPublishing(Integer yearPublishing) { this.yearPublishing = yearPublishing; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return Objects.equals(id, book.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}