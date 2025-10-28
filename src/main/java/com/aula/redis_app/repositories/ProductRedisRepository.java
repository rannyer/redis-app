package com.aula.redis_app.repositories;

import com.aula.redis_app.models.ProductRedis;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRedisRepository extends CrudRepository<ProductRedis, Long> {


}
