package com.example.pizza_mongo.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.pizza_mongo.model.Bebidas;
import com.example.pizza_mongo.repository.BebidasRepository;

@Service
public class BebidasService {
    @Autowired
	private BebidasRepository repo;
    @Autowired
	private MongoTemplate mongoTemplate;

    public List<Bebidas> getAll() {
		return repo.findAll();
	}

    public Iterable<Bebidas> searchByName(@PathVariable String name) {
        Query query = new Query();
		query.addCriteria(Criteria.where("name").regex("^"+name));
        List<Bebidas> resources = mongoTemplate.find(query, Bebidas.class);
		return resources;
    }

    public void add(Bebidas resource){
        repo.save(resource);
    }

    public void update(Bebidas resource, String id){
        repo.findById(id).get();
		resource.setId(id);
		repo.save(resource);
    }

    public void delete(String id){
        repo.findById(id).get();
		repo.deleteById(id);
    }
}
