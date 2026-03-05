package com.example.listycity;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CityListTest{
    private CityList mockCityList(){
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
    }

    private City mockCity(){
        return new City("Edmonton", "Alberta");
    }

    @Test
    void testAdd(){
        CityList cityList = mockCityList();
        assertEquals(cityList.getCities().size(), 1);

        City city = mockCity();
        cityList.add(city);

        assertEquals(cityList.getCities().size(), 2);
        assertTrue(cityList.getCities().contains(city));
    }

    @Test
    void addTestException(){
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
        // This line checks if the first city in the cityList (retrieved by cityList.getCities().get(0))
        // is the same as the city returned by mockCity()
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));
        // This pushes down the original city
        City city = new City("Charlottetown", "Prince Edward Island");
        cityList.add(city);
        // Now the original city should be at position 1
        assertEquals(0, city.compareTo(cityList.getCities().get(0)));
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));
    }

    @Test
    void hasCity(){
        // return true if it belongs in the list and false if it doesn't
        CityList cityList = mockCityList();
        City city = mockCity();
        assertTrue(cityList.getCities().contains(city));
        City city2 = new City("Yellowknife", "Northwest Territories");
        assertFalse(cityList.getCities().contains(city2));
    }

    @Test
    void testDelete(){
        CityList cityList = mockCityList();
        City city = mockCity();
        assertEquals(cityList.getCities().size(), 1);

        cityList.delete(city);

        assertFalse(cityList.getCities().contains(city));
        assertEquals(cityList.getCities().size(), 0);

        assertThrows(IllegalArgumentException.class, () -> {
            cityList.delete(city);
        });
    }
}
