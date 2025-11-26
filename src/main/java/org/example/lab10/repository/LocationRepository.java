package org.example.lab10.repository;

import org.example.lab10.model.Location;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.Optional;

@RepositoryRestResource(path = "locations", collectionResourceRel = "locations")
public interface LocationRepository extends JpaRepository<Location, Long> {
    Page<Location> findByCountryIgnoreCase(String country, Pageable pageable);
    Optional<Location> findByCityIgnoreCase(String city);
}