package com.shehnaz.repository;

import com.shehnaz.entity.Tourist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ITouristRepository extends JpaRepository<Tourist,Integer> {
}
