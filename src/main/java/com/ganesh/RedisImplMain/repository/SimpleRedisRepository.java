package com.ganesh.RedisImplMain.repository;

import com.ganesh.RedisImplMain.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SimpleRedisRepository extends JpaRepository<Product, Long> {

}
