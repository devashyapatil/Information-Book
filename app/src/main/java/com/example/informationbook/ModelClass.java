package com.example.informationbook;

/**
 * ModelClass is a simple data model that holds information
 * about each card item displayed in the RecyclerView.
 *
 * It contains two main properties:
 * 1. imageename → the name of the drawable image resource
 * 2. category → the category name (e.g., Countries, Gamers, Museums, Wonders)
 */
public class ModelClass {

    // Stores the name of the drawable image (e.g., "india_flag", "museum_icon")
    private String imageename;

    // Stores the category text (e.g., "Countries", "Gamers")
    private String category;

    /**
     * Constructor to initialize the model object.
     *
     * @param imageename The name of the drawable image
     * @param category   The category name
     */
    public ModelClass(String imageename, String category) {
        this.imageename = imageename;
        this.category = category;
    }

    /**
     * Getter method for imageename.
     * Used in AdapterClass to load the correct image for each card.
     *
     * @return The image resource name (String)
     */
    public String getImageename() {
        return imageename;
    }

    /**
     * Getter method for category.
     * Used in AdapterClass to set the category text in the card.
     *
     * @return The category name (String)
     */
    public String getCategory() {
        return category;
    }
}
