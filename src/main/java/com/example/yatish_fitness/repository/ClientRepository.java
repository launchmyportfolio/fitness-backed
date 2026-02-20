package com.example.yatish_fitness.repository;

import com.example.yatish_fitness.model.Client;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ClientRepository extends MongoRepository<Client, String> {
}
