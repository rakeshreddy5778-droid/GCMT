package com.gcmt.green_material_tracker.model;
import jakarta.persistence.*;
@Entity
@Table(name = "materials")
public class Material {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String category;
    private String type;
    private String substituteFor;
    private double costPerUnit;
    private String unit;
    private int ecoScore;
    private String strength;
    private String durability;
    private String envBenefit;
    private String availability;
    private String supplier;
    private double rating;
    private String imageFilename;
    private String buyLink;
    @Column(length = 1000)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getSubstituteFor() { return substituteFor; }
    public void setSubstituteFor(String substituteFor) { this.substituteFor = substituteFor; }
    public double getCostPerUnit() { return costPerUnit; }
    public void setCostPerUnit(double costPerUnit) { this.costPerUnit = costPerUnit; }
    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }
    public int getEcoScore() { return ecoScore; }
    public void setEcoScore(int ecoScore) { this.ecoScore = ecoScore; }
    public String getStrength() { return strength; }
    public void setStrength(String strength) { this.strength = strength; }
    public String getDurability() { return durability; }
    public void setDurability(String durability) { this.durability = durability; }
    public String getEnvBenefit() { return envBenefit; }
    public void setEnvBenefit(String envBenefit) { this.envBenefit = envBenefit; }
    public String getAvailability() { return availability; }
    public void setAvailability(String availability) { this.availability = availability; }
    public String getSupplier() { return supplier; }
    public void setSupplier(String supplier) { this.supplier = supplier; }
    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }
    public String getImageFilename() { return imageFilename; }
    public void setImageFilename(String imageFilename) { this.imageFilename = imageFilename; }
    public String getBuyLink() { return buyLink; }
    public void setBuyLink(String buyLink) { this.buyLink = buyLink; }
}
