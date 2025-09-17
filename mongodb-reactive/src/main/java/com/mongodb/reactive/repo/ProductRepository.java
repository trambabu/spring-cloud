package com.mongodb.reactive.repo;

import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Range;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.data.mongodb.repository.config.EnableReactiveMongoRepositories;
import org.springframework.stereotype.Repository;

import com.mongodb.reactive.dto.ProductDto;
import com.mongodb.reactive.model.Product;

import reactor.core.publisher.Flux;
//@EnableReactiveMongoRepositories
@Repository
//@JaversSpringDataAuditable
public interface ProductRepository extends ReactiveMongoRepository<Product,String> {
    Flux<ProductDto> findByPriceBetween(Range<Double> priceRange);
}

//@Repository
////@JaversSpringDataAuditable
//public interface ProductRepository extends MongoRepository<Product,String> {
//  Flux<ProductDto> findByPriceBetween(Range<Double> priceRange);
//}


//MongoRepository