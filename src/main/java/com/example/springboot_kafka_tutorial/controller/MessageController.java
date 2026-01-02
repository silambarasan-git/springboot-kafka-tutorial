package com.example.springboot_kafka_tutorial.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.springboot_kafka_tutorial.kafkaproducer.KafkaProducer;

@RestController
@RequestMapping("api/v1/kafka")
public class MessageController {

	private KafkaProducer kafkaProducer;

	public MessageController(KafkaProducer kafkaProducer) {
		super();
		this.kafkaProducer = kafkaProducer;
	}
	@GetMapping("publish")
	public ResponseEntity<String> publish(@RequestParam("msg")String  msg){
		 kafkaProducer.sendMsg(msg);
		 return ResponseEntity.ok("Message sent successfully");
		
	}
	
	
}
