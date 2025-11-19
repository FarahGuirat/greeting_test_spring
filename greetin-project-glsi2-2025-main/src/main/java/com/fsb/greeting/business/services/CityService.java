package com.fsb.greeting.business.services;

public interface CityService {
    List<City> getAllCities ();
    void deletCity (Long id);
        //Update
    City updateCity(Long id,City city);
}
