package projetofinal.mod04_produtor.configurations;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;



@Configuration
public class NotificacaoTopicConfig {

    @Bean
    public NewTopic topic(
            @Value("${spring.kafka.topic.notificacao-topic}") String nome,
            @Value("${spring.kafka.partitions}") int particoes,
        @Value("${spring.kafka.replicas}") short replicas
    ) {

        return new NewTopic(nome, particoes, replicas);
    }

}

