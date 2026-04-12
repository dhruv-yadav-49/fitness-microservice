package com.fitness.aiservice.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class MqConfig {

    private final AppProperties appProperties;

    @Bean
    public Queue aiQueue() {
        return new Queue(appProperties.getRabbitmq().getQueue().getName(), true);
    }

    @Bean
    public TopicExchange aiExchange() {
        return new TopicExchange(appProperties.getRabbitmq().getExchange().getName());
    }

    @Bean
    public Binding binding() {
        return BindingBuilder.bind(aiQueue())
                .to(aiExchange())
                .with(appProperties.getRabbitmq().getRouting().getKey());
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new JacksonJsonMessageConverter();
    }
}
