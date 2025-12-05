package com.example.RabbitMQ.Controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.RabbitMQ.Config.RabbitMQConfig;
import com.example.RabbitMQ.Producer.RabbitMQProducer;

@RestController
public class RabbitMQController {
	private static Logger logger=LoggerFactory.getLogger(RabbitMQController.class);
	
	private RabbitMQProducer rabbitMQProducer;

	public RabbitMQController(RabbitMQProducer rabbitMQProducer) {
		
		this.rabbitMQProducer = rabbitMQProducer;
	}
	@GetMapping("/get")
	public String send(@RequestParam String message)
	{
	rabbitMQProducer.sendMessage(message);
		return "Message send successfully";
	}
	
}
