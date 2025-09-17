package com.javatechie.cloud.stream.api.dto.converters;

import org.apache.kafka.common.errors.SerializationException;
import org.apache.kafka.common.serialization.Serializer;
//import org.apache.logging.log4j.message.Message;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.javatechie.cloud.stream.api.dto.OrderEvent;

public class MessageSerializer implements Serializer<OrderEvent>{

	 private final ObjectMapper objectMapper = new ObjectMapper();

	    @Override
	    public byte[] serialize(String topic, OrderEvent data) {
	        try {
	            return objectMapper.writeValueAsBytes(data);
	        } catch (JsonProcessingException e) {
	            throw new SerializationException(e);
	        }

	    }

}
