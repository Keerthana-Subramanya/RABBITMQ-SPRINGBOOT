package com.example.JSONRabbitMQ.consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import com.example.JSONRabbitMQ.dto.User;


@Service
public class JSONRabbitmqConsumer {
	private static Logger logger=LoggerFactory.getLogger(JSONRabbitmqConsumer.class);
	//@RabbitListener(queues = {"${rabbitmq.jsonqueue.name}"})
		public void consume(User user)
		{
			logger.info("Consumer message"  + user);
		}
		
		
	}


