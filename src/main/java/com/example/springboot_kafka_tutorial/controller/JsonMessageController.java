package com.example.springboot_kafka_tutorial.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.springboot_kafka_tutorial.kafkaproducer.JsonKafkaProducer;
import com.example.springboot_kafka_tutorial.model.User;

@RestController
@RequestMapping("api/v1/kafka")
public class JsonMessageController {
	
	private static final Logger log= LoggerFactory.getLogger(JsonMessageController.class);
	
	private JsonKafkaProducer jsonKafkaProducer;

	public JsonMessageController(JsonKafkaProducer jsonKafkaProducer) {
		super();
		this.jsonKafkaProducer = jsonKafkaProducer;
	}
	
	@PostMapping("/publish")
	public ResponseEntity<String> publish(User user){
		jsonKafkaProducer.sendMessage(user);
		return ResponseEntity.ok("Json Message sent to kafka topic");
	}

}
