package com.diego.ecommerce.order.messaging;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration 
public class RabbitConfig {
    public static final String EXCHANGE = "pedidos.exchange";
    public static final String QUEUE_PEDIDO_CRIADO = "pedido.criado";
    public static final String ROUTING_PEDIDO_CRIADO = "pedido.criado";

    @Bean 
    public DirectExchange pedidosExchange(){
        return new DirectExchange(EXCHANGE);
    }

    @Bean 
    public Queue pedidoCriadoQueue(){
        return QueueBuilder.durable(QUEUE_PEDIDO_CRIADO).build();
    }

    @Bean
    public Binding pedidoCriadoBinding(Queue pedidoCriadoQueue, DirectExchange pedidosExchange){
        return BindingBuilder.bind(pedidoCriadoQueue)
                .to(pedidosExchange)
                .with(ROUTING_PEDIDO_CRIADO);
    }

    @Bean
    public MessageConverter messageConverter(){
        return new JacksonJsonMessageConverter();
    }
}
