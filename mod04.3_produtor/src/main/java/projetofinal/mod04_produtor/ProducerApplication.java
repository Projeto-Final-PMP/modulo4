package projetofinal.mod04_produtor;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import projetofinal.mod04_produtor.entities.Notificacao;
import projetofinal.mod04_produtor.kafka.NotificacaoEventProducer;



@SpringBootApplication
public class ProducerApplication implements CommandLineRunner {

	private final NotificacaoEventProducer eventProducer;

	public ProducerApplication(NotificacaoEventProducer eventProducer) {

		this.eventProducer = eventProducer;
	}


	public static void main(String[] args) {

		SpringApplication.run(ProducerApplication.class, args);
	}


	
	@Override
	public void run(String... args) throws Exception {

		eventProducer.enviarNotificacao(

			new Notificacao(

				"mariane@email.com",
				"Projeto Final - Módulo 04",
				"Essa mensagem foi enviada por um produtor Kafka",
				"EMAIL"
			)
		);
	}


}


