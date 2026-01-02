package com.example.springboot_kafka_tutorial.consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.example.springboot_kafka_tutorial.model.User;

@Service
public class JsonKafaConsumer {
	private static final Logger log= LoggerFactory.getLogger(KafkaConsumer.class);
	
	@KafkaListener(topics = "jsonDemoTopics",groupId = "myGroup")
	public void consume(User user) {
		log.info(String.format("Json message received -> %s", user.toString()));
		
	}
}
