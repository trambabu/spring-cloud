package com.mongodb.reactive;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.ReactiveAuditorAware;
import org.springframework.data.mongodb.config.EnableReactiveMongoAuditing;
import org.springframework.data.mongodb.repository.config.EnableReactiveMongoRepositories;

import reactor.blockhound.BlockHound;
import reactor.core.publisher.Mono;



//@Configuration
@SpringBootApplication
//@EnableReactiveMongoAuditing
//@EnableReactiveMongoRepositories
public class MongodbReactiveApplication {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SpringApplication.run(MongodbReactiveApplication.class, args);
	}

//	@Bean
//    ReactiveAuditorAware<String> auditorAware() {
//        return () -> Mono.just("hantsy");
//    }
	
//	@Configuration
//	@EnableReactiveMongoAuditing
//	class DataConfig{
//
//	    @Bean
//	    ReactiveAuditorAware<String> auditorAware() {
//	        return () -> Mono.just("hantsy");
//	    }
//	}
}
