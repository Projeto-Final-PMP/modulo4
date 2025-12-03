package projetofinal.mod04_consumidor01.configuration;

import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.boot.autoconfigure.kafka.KafkaProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.support.mapping.DefaultJackson2JavaTypeMapper;
import org.springframework.kafka.support.serializer.JsonDeserializer;

import projetofinal.mod04_consumidor01.entities.Notificacao;





@Configuration
public class KafkaConsumerConfig {


    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, Notificacao> kafkaListenerFactory(
            final KafkaProperties kafkaProperties) {
        var factory = new ConcurrentKafkaListenerContainerFactory<String, Notificacao>();
        factory.setConsumerFactory(consumerFactory(kafkaProperties));
        return factory;
    }


    private ConsumerFactory<String, Notificacao> consumerFactory(final KafkaProperties kafkaProperties) {
        DefaultJackson2JavaTypeMapper typeMapper = new DefaultJackson2JavaTypeMapper();
        typeMapper.addTrustedPackages("*");
        JsonDeserializer<Notificacao> valueDeserializer = new JsonDeserializer<>(Notificacao.class);
        valueDeserializer.setTypeMapper(typeMapper);
        valueDeserializer.setUseTypeMapperForKey(true);
        return new DefaultKafkaConsumerFactory<>(
                kafkaProperties.buildConsumerProperties(),
                new StringDeserializer(),
                valueDeserializer);
    }
    
}


