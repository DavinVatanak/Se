package com.database_themyleaf.database_themyleaf;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "products")
public class ProductEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    public String name;
    public String description;
    public double price;
    public String image_path;
    @CreationTimestamp
    public LocalDateTime created_at;
    @UpdateTimestamp
    public LocalDateTime updated_at;

    public ProductEntity() {
    }

    public ProductEntity(String name, double price, String description, String image_path) {
        this.name = name;
        this.price = price;
        this.description = description;
        this.image_path = image_path;
    }

    @ManyToOne
    @JoinColumn(name = "user_id")
    public UserEntity user;
}
