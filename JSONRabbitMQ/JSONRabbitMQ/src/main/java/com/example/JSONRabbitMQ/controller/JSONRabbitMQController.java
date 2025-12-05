package com.example.JSONRabbitMQ.controller;

import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.JSONRabbitMQ.Producer.JSONRabbitMQProducer;
import com.example.JSONRabbitMQ.dto.User;

@RestController
public class JSONRabbitMQController {
	
	private JSONRabbitMQProducer jsonRabbitMQProducer;

	public JSONRabbitMQController(JSONRabbitMQProducer jsonRabbitMQProducer) {
		super();
		this.jsonRabbitMQProducer = jsonRabbitMQProducer;
	}

	@PostMapping("/create")
	public String create(@RequestBody User user)

	{
		jsonRabbitMQProducer.send(user);
		return "USER CREATE SUCCESSFULLY";
	}
}
