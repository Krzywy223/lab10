package org.example.lab10.model;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "locations")
public class Location {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String city;
    @Column(nullable = false)
    private String country;

    @OneToMany(
            mappedBy = "location",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private Set<Meteo> meteoData = new HashSet<>();

    public Location() {
    }
    public Location(String city, String country) {
        this.city = city;
        this.country = country;
    }

    public Long getId() {
        return id;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public Set<Meteo> getMeteoData() {
        return meteoData;
    }

    public void setMeteoData(Set<Meteo> meteoData) {
        this.meteoData = meteoData;
    }

    public void addMeteo(Meteo meteo) {
        meteoData.add(meteo);
        meteo.setLocation(this);
    }

    public void removeMeteo(Meteo meteo) {
        meteoData.remove(meteo);
        meteo.setLocation(null);
    }
}