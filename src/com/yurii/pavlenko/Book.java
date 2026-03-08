package com.yurii.pavlenko;

/**
 * Book blueprint for the digital library.
 * Description: Stores book attributes and provides a method to display them.
 */
public class Book {
    // Attributes (State)
    public String title;
    public int pages;

    /**
     * Method to display the book's information (Behavior).
     */
    public void printInfo() {
        System.out.println("Title: " + title + ", pages: " + pages);
    }
}