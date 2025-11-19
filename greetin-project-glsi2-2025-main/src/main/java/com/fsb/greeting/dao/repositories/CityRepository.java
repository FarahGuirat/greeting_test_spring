package com.fsb.greeting.dao.repositories;

import org.springframework.stereotype.Repository;

@Repository
public interface CityRepository {
    public interface CityRepository extends JpaRepository <City,Long>{}
}
