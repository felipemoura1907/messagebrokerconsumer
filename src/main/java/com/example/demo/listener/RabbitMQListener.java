package com.example.demo.listener;

import com.example.demo.constantes.RabbitMQConstantes;
import com.example.demo.dto.EstoqueDto;
import com.example.demo.dto.PrecoDto;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class RabbitMQListener {

    @RabbitListener(queues = RabbitMQConstantes.FILA_ESTOQUE)
   public void receberEstoque(EstoqueDto estoqueDto) {
        System.out.println("=== [ESTOQUE RECEBIDO] ===");
        System.out.println("Produto : " + estoqueDto.codigoproduto);
        System.out.println("Quantidade: " + estoqueDto.quantidade);
    }

    @RabbitListener(queues = RabbitMQConstantes.FILA_PRECO)
    public void receberPreco(PrecoDto precoDto) {
        System.out.println("=== [PREÇO RECEBIDO] ===");
        System.out.println("Produto : " + precoDto.codigoproduto);
        System.out.println("Preço: " + precoDto.preco);
    }
}
