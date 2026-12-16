package com.hilaleyn.vocabulary_api.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class RabbitMQConfig {

    public static final String QUEUE_NAME ="vocabulary-queue";
    public static final String EXCHANGE_NAME ="vocabulary-exchange";
    public static final String ROUTING_KEY="vocabulary-routing-key";


    @Bean
    public Queue queue(){
        return new Queue(QUEUE_NAME, true);
    }


    @Bean
    public DirectExchange exchange(){
        return new DirectExchange(EXCHANGE_NAME);
    }

    @Bean
    public Binding vocabularyBinding(Queue queue, DirectExchange exchange) {
        return BindingBuilder.bind(queue).to(exchange).with(ROUTING_KEY);
    }

    @Bean
    public MessageConverter converter () {
        return new Jackson2JsonMessageConverter();
    }
}


