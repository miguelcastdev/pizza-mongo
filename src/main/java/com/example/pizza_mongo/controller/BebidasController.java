package com.example.pizza_mongo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.pizza_mongo.service.BebidasService;
import com.example.pizza_mongo.model.Bebidas;

@RestController
@RequestMapping("bebidas")
public class BebidasController {
	//
    @Autowired
	private BebidasService service;
	private final MongoTemplate mongoTemplate;

    @Autowired
    public BebidasController(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
		//
    }
	@GetMapping()
	public Iterable<Bebidas> getAll() {
		return service.getAll();
	}
	
	@GetMapping("{name}")
	public Iterable<Bebidas> searchByName(@PathVariable String name) {
		return service.searchByName(name);
	}
	//
	public List<Bebidas> getProductos() {
    return mongoTemplate.findAll(Bebidas.class, "bebidas");
}
	
	@PostMapping()
	public ResponseEntity<?> add(@RequestBody Bebidas resource) {
		service.add(resource);
		return new ResponseEntity<String>("Saved record", HttpStatus.OK);
	}
	
	@PutMapping("{id}")
	public ResponseEntity<?> update(@RequestBody Bebidas resource, @PathVariable String id) {
		service.update(resource, id);
		return new ResponseEntity<String>("Updated record", HttpStatus.OK);
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<?> delete(@PathVariable String id) {
		service.delete(id);
		return new ResponseEntity<String>("Deleted record", HttpStatus.OK);
	}
}
