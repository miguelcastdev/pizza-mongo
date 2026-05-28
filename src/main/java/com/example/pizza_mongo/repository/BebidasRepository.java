package com.example.pizza_mongo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.pizza_mongo.model.Bebidas;

@Repository
public interface BebidasRepository extends MongoRepository<Bebidas, String> {
    
}