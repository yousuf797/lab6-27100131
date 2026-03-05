package com.example.listycity;

import java.util.ArrayList;
import java.util.List;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable<City> {
    private String city;
    private String province;

    /**
     * Creates a city with a name and a province
     * @param city
     * name of the city
     * @param province
     * name of the province
     */
    City(String city, String province){
        this.city = city;
        this.province = province;
    }

    /**
     * This returns the name of the city
     * @return
     * name of the city
     */
    String getCityName(){
        return this.city;
    }

    /** This returns the name of the province
     * @return
     * name of the province
     */
    String getProvinceName(){
        return this.province;
    }

    /**
     * This compares to cities on the basis of their names
     * @param o
     * This is the new city to be compared with this city
     * @return
     * true if the cities are the same, false otherwise
     */
    @Override
    public int compareTo(City o) {
        return this.city.compareTo(o.getCityName());
    }

}



