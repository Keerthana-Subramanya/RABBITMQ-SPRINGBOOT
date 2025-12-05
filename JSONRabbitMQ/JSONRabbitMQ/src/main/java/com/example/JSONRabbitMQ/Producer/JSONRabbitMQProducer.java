
package com.example.JSONRabbitMQ.Producer;

import org.slf4j.Logger;


import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.example.JSONRabbitMQ.dto.User;



@Service
public class JSONRabbitMQProducer {

	@Value("${rabbitmq.jsonexchange.name}")
	private String exchange;

	@Value("${rabbitmq.jsonrouting.key}")
	private String json_routing_key;

	private static Logger logger = LoggerFactory.getLogger(JSONRabbitMQProducer.class);
	
	private RabbitTemplate rabbitTemplate;

	public JSONRabbitMQProducer(RabbitTemplate rabbitTemplate) {
		
		this.rabbitTemplate = rabbitTemplate;
	}

	public void send(User user) {
		logger.info("JSON PRODUCER-----------" + user);
		rabbitTemplate.convertAndSend(exchange, json_routing_key, user);
	}
}
