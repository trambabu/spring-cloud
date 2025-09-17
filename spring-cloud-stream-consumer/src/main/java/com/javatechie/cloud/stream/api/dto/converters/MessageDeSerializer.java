package com.javatechie.cloud.stream.api.dto.converters;

import java.io.IOException;

import org.apache.kafka.common.errors.SerializationException;
import org.apache.kafka.common.serialization.Deserializer;
//import org.apache.logging.log4j.message.Message;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.javatechie.cloud.stream.api.dto.OrderEvent;

public class MessageDeSerializer implements Deserializer<OrderEvent>{
	private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public OrderEvent deserialize(String topic, byte[] data) {
        try {
            return objectMapper.readValue(new String(data), OrderEvent.class);
        } catch (IOException e) {
            throw new SerializationException(e);
        }
    }
}
