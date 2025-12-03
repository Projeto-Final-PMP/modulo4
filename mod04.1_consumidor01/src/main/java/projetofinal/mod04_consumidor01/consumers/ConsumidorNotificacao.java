package projetofinal.mod04_consumidor01.consumers;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.kafka.retrytopic.TopicSuffixingStrategy;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.retry.annotation.Backoff;
import org.springframework.stereotype.Component;

import projetofinal.mod04_consumidor01.entities.Notificacao;



@Component
public class ConsumidorNotificacao {


    @RetryableTopic(
        backoff = @Backoff(delay = 15000, multiplier = 2.0, maxDelay = 54000),
        topicSuffixingStrategy = TopicSuffixingStrategy.SUFFIX_WITH_INDEX_VALUE
    )
    @KafkaListener(
        topics = "${spring.kafka.topic.notificacao-topic}",
        groupId = "${spring.kafka.consumer.group-id}",
        containerFactory = "kafkaListenerFactory"
    )
    public void consumer(@Payload ConsumerRecord<String, Notificacao> consumerRecord) {
        
        System.out.println("MENSAGEM LIDA PELO CONSUMIDOR 01:");
        System.out.println("KEY: " + consumerRecord.key());
        System.out.println("Destinatário: " + consumerRecord.value().destinatario());
        System.out.println("Título: " + consumerRecord.value().titulo());
        System.out.println("Tipo: " + consumerRecord.value().tipo());
        System.out.println("Mensagem: " + consumerRecord.value().mensagem());
        System.out.println("------------------------");
        System.out.println();
        System.out.println();


    }
}

