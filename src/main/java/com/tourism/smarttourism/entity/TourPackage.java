package com.tourism.smarttourism.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class TourPackage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String image;
    private double price;
    private String hotel;

    private String day1Menu;
    private String day2Menu;
    private String day3Menu;

    @ElementCollection
    private List<String> places;

    // ✅ DEFAULT CONSTRUCTOR (VERY IMPORTANT)
    public TourPackage() {
    }

    // ✅ GETTERS & SETTERS

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getImage() {
        return image;
    }

    public double getPrice() {
        return price;
    }

    public String getHotel() {
        return hotel;
    }

    public String getDay1Menu() {
        return day1Menu;
    }

    public String getDay2Menu() {
        return day2Menu;
    }

    public String getDay3Menu() {
        return day3Menu;
    }

    public List<String> getPlaces() {
        return places;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setHotel(String hotel) {
        this.hotel = hotel;
    }

    public void setDay1Menu(String day1Menu) {
        this.day1Menu = day1Menu;
    }

    public void setDay2Menu(String day2Menu) {
        this.day2Menu = day2Menu;
    }

    public void setDay3Menu(String day3Menu) {
        this.day3Menu = day3Menu;
    }

    public void setPlaces(List<String> places) {
        this.places = places;
    }
}