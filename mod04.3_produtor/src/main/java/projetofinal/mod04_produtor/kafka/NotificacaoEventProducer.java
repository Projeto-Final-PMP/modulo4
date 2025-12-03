package projetofinal.mod04_produtor.kafka;

import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import projetofinal.mod04_produtor.entities.Notificacao;



@Component
public class NotificacaoEventProducer {


    private final String topic;
    private final KafkaTemplate<String, Notificacao> kafkaTemplate;



    public NotificacaoEventProducer(
        KafkaTemplate<String, Notificacao> kafkaTemplate,
        @Value("${spring.kafka.topic.notificacao-topic}") String topic
    ) {

        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    public void enviarNotificacao(Notificacao notificacao)
        throws ExecutionException, InterruptedException, TimeoutException {

        kafkaTemplate.send(topic, UUID.randomUUID().toString(), notificacao).get(5000, TimeUnit.MILLISECONDS);
    }
}

