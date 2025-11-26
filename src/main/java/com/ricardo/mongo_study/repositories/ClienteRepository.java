package com.ricardo.mongo_study.repositories;

import com.ricardo.mongo_study.models.Cliente;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ClienteRepository extends MongoRepository<Cliente,String> {

}
