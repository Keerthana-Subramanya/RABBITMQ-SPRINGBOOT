package com.example.JSONRabbitMQ.config;

import org.slf4j.Logger;


import org.slf4j.LoggerFactory;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;



@Configuration
public class JSONRabbitmqConfig {
	private static Logger logger = LoggerFactory.getLogger(JSONRabbitmqConfig.class);

	

	@Value("${rabbitmq.jsonexchange.name}")
	private String jsonexchange;

	

	@Value("${rabbitmq.jsonqueue.name}")
	private String jsonqueue;

	@Value("${rabbitmq.jsonrouting.key}")
	private String json_routing_key;

	@Bean
	public Queue queue() {
		return new Queue(jsonqueue);
	}

	@Bean
	public TopicExchange exchange() {
		return new TopicExchange(jsonexchange);
	}

	// binding exchange to queue using routing key
@Bean
	public Binding binding() {
		logger.info(" JSON -----MESSAGE BINDING");
		return BindingBuilder.bind(queue()).to(exchange()).with(json_routing_key);
	}

	@Bean
	public MessageConverter converter() {
		return new Jackson2JsonMessageConverter();
	}

	@Bean
	public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory) {
		RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
		rabbitTemplate.setMessageConverter(converter());
		return rabbitTemplate;
	}

}
