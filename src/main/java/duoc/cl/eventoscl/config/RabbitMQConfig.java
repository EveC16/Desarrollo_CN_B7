package duoc.cl.eventoscl.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.connection.CachingConnectionFactory;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

	public static final String MAIN_QUEUE = "QueueTicket";
	public static final String MAIN_EXCHANGE = "ExchangeTicket";

    @Value("${spring.rabbitmq.host}")
	private String host;

	@Value("${spring.rabbitmq.port}")
	private int port;

	@Value("${spring.rabbitmq.username}")
	private String username;

	@Value("${spring.rabbitmq.password}")
	private String password;

    // Transforma a json un mensaje 
	@Bean
    MessageConverter messageConverter() {
            return new JacksonJsonMessageConverter();
    }

    // Permite llegar al servidor
	@Bean
	CachingConnectionFactory connectionFactory() {

		CachingConnectionFactory factory = new CachingConnectionFactory();
		factory.setHost(host);
		factory.setPort(port);
		factory.setUsername(username);
		factory.setPassword(password);
		return factory;
	}

    // Crea la cola
	@Bean
	Queue QueueTicket() {

		return new Queue(MAIN_QUEUE, true, false, false, null);
        
	}

    // Crea el exchange
	@Bean
	DirectExchange ExchangeTicket() {

		return new DirectExchange(MAIN_EXCHANGE);
	}

    // Crea binding que conecta la cola con el exchange
	@Bean
	Binding binding(Queue QueueTicket, DirectExchange ExchangeTicket) {

		return BindingBuilder.bind(QueueTicket).to(ExchangeTicket).with("");
	}

}
