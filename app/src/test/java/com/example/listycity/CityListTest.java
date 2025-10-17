package com.example.listycity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CityListTest {

    private CityList mockCityList() {
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
    }

    private City mockCity() {
        return new City("Edmonton", "Alberta");
    }
    @Test
    void testAdd() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.getCities().size());

        City city = new City("Regina", "Saskatchewan");
        cityList.add(city);

        assertEquals(2, cityList.getCities().size());
        assertTrue(cityList.getCities().contains(city));
    }
    @Test
    void testAddException() {
        CityList cityList = mockCityList();
        City city = new City("Yellowknife", "Northwest Territories");
        cityList.add(city);
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.add(city);
        });
    }

    @Test
    void testGetCities() {
        CityList cityList = mockCityList();

        // Check if the first city is the same as mockCity()
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));

        // Add another city — this should appear before or after alphabetically (sorted)
        City city = new City("Charlottetown", "Prince Edward Island");
        cityList.add(city);

        // The list is sorted alphabetically, so "Charlottetown" should come before "Edmonton"
        assertEquals(0, city.compareTo(cityList.getCities().get(0)));
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));
    }

    @Test
    // checks if it exists
    void testHasCity() {
        CityList cityList = mockCityList();
        City existing = cityList.getCities().get(0);
        assertTrue(cityList.hasCity(existing));
        // not in list
        City notInlist = new City("Regina", "Saskatchewan");
        assertFalse(cityList.hasCity(notInlist));
    }

    @Test
    //checks that delete actually deletes the city
    void testDelete() {
        CityList cityList = mockCityList();
        City existing = cityList.getCities().get(0);

        assertTrue(cityList.hasCity(existing));
        cityList.delete(existing);
        assertFalse(cityList.hasCity(existing));
    }

    @Test
    //makes sure an error is thrown if no city isnt found.
    void testDeleteException(){
        CityList cityList = mockCityList();
        City notInlist = new City("YellowKnife", "Northwest Territories");

        assertThrows(IllegalArgumentException.class, ()->{
            cityList.delete(notInlist);
        });
    }

    @Test
    // confirms count matches no of cities added
    void testCountCities(){
        CityList cityList = mockCityList();
        assertEquals(1, cityList.countCities());

        cityList.add(new City("Regina", "Saskatchewan"));
        assertEquals(2, cityList.countCities());
    }

}
