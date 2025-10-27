package com.tcna.springboot.repositories;

import com.tcna.springboot.entities.Editorial;
import com.tcna.springboot.entities.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EditorialRepository extends JpaRepository<Editorial,Long> {

    Optional<Editorial> findByNombre(String nombre);

}
