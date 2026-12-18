package com.training.designpatterns.behavioral;

/**
 * Iterator Pattern
 * Provides a way to access elements of a collection sequentially
 */
public class IteratorPattern {

    // Iterator interface
    interface Iterator<T> {
        boolean hasNext();
        T next();
    }

    // Aggregate interface
    interface Aggregate<T> {
        Iterator<T> createIterator();
    }

    // Concrete collection
    static class BookCollection implements Aggregate<Book> {
        private Book[] books;
        private int size = 0;

        public BookCollection(int capacity) {
            books = new Book[capacity];
        }

        public void addBook(Book book) {
            if (size < books.length) {
                books[size++] = book;
            }
        }

        @Override
        public Iterator<Book> createIterator() {
            return new BookIterator(books, size);
        }
    }

    // Concrete iterator
    static class BookIterator implements Iterator<Book> {
        private Book[] books;
        private int position = 0;
        private int size;

        public BookIterator(Book[] books, int size) {
            this.books = books;
            this.size = size;
        }

        @Override
        public boolean hasNext() {
            return position < size;
        }

        @Override
        public Book next() {
            if (hasNext()) {
                return books[position++];
            }
            throw new RuntimeException("No more elements");
        }
    }

    // Book class
    static class Book {
        private String title;
        private String author;

        public Book(String title, String author) {
            this.title = title;
            this.author = author;
        }

        @Override
        public String toString() {
            return "'" + title + "' by " + author;
        }
    }

    public static void main(String[] args) {
        // Create book collection
        BookCollection library = new BookCollection(5);

        // Add books
        library.addBook(new Book("Design Patterns", "Gang of Four"));
        library.addBook(new Book("Clean Code", "Robert Martin"));
        library.addBook(new Book("Head First Java", "Kathy Sierra"));
        library.addBook(new Book("Effective Java", "Joshua Bloch"));

        // Iterate through collection
        Iterator<Book> iterator = library.createIterator();

        System.out.println("Books in library:");
        while (iterator.hasNext()) {
            System.out.println("- " + iterator.next());
        }
    }
}