package com.example.listycity;

import java.util.ArrayList;

import java.util.Collections;
import java.util.List;

/**
 * This is a class that keeps a list of city objects.
 */
public class CityList {
    private List<City> cities = new ArrayList<>();

    /**
     * This adds a city to the list if the city does not exist.
     * @param city This is a candidate city to add.
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * This returns a sorted list of cities.
     * @return the sorted list.
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     * checks if the city exists in the list
     * @param city city to check
     * @return true if city is in the list if not false
     */
    public boolean hasCity(City city){
        return cities.contains(city);
    }

    /**
     * delete a city from the list
     * @param city city to delete
     * @throws IllegalArgumentException if the city is not found
     */
    public void delete(City city){
        if (!cities.contains(city)){
            throw new IllegalArgumentException("City not found");
        }
        cities.remove(city);
    }

    /**
     * counts total number of cities in the list
     * @return the total number of cities
     */
    public int countCities(){
        return cities.size();
    }

}

