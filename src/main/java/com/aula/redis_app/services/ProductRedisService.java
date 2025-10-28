package com.aula.redis_app.services;

import com.aula.redis_app.models.ProductRedis;
import com.aula.redis_app.repositories.ProductRedisRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProductRedisService {
    private final ProductRedisRepository repo;

    public ProductRedisService(ProductRedisRepository repo) {
        this.repo = repo;
    }

    public ProductRedis save(ProductRedis productRedis){

        return repo.save(productRedis);
    }

    public Iterable<ProductRedis> findAll(){
        return repo.findAll();
    }

    public Optional<ProductRedis> findByid(Long id){
        return repo.findById(id);
    }

    public void delete(Long id){
        repo.deleteById(id);
    }
}
