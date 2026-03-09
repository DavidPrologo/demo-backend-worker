package br.com.davidsilva.demo_backend_worker.consumer;

import java.util.Random;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.Message;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import br.com.davidsilva.demo_backend_worker.producer.PagamentoErroProdutor;
import br.com.davidsilva.demo_backend_worker.producer.PagamentoSucessoProdutor;

@Component
public class PagamentoRequestConsumer {
    @Autowired private PagamentoErroProdutor erroProdutor;
    @Autowired private PagamentoSucessoProdutor sucessoProdutor;

    @RabbitListener(queues = "pagamento-request-sucesso-queue")
    public void receberMensagem(String mensagem) {
        System.out.println(mensagem);
        if(new Random().nextBoolean()){
            erroProdutor.gerarResposta("Mensagem de sucesso Pagamento " + mensagem);
        } else {
            sucessoProdutor.gerarResposta("ERRO no pagamento " + mensagem);
        }
    }

}