package com.yurii.pavlenko;

/**
 * Main library scenario.
 * Description: Digitizes a specific book and triggers its self-presentation method.
 */
public class Solution {

    public static void main(String[] args) {
        // Create a new Book instance
        Book myBook = new Book();

        // Assign values to the book's fields
        myBook.title = "Java for Beginners";
        myBook.pages = 350;

        // Ask the book to present itself
        myBook.printInfo();
    }
}