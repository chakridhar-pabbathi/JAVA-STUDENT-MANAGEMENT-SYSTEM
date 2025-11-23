package com.airtribe.studentmanagement.interface_;

/**
 * Searchable interface demonstrating interface usage
 * Classes implementing this can be searched
 */
public interface Searchable {
    /**
     * Checks if the object matches the search term
     * @param searchTerm the term to search for
     * @return true if matches, false otherwise
     */
    boolean matches(String searchTerm);
}
