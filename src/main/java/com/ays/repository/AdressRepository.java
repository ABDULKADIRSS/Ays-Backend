package com.ays.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ays.entity.Adress;

@Repository
public interface AdressRepository extends JpaRepository <Adress,Long>{

    List<Adress> findByUserId(Long id);

    Optional<Adress> save(Long id);
    
    



}
