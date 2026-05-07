package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedidos.listener;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.fag.lucasmartins.arquitetura_software.application.ports.in.service.PedidoServicePort;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedidos.dto.PedidoEventDto;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedidos.mapper.PedidoDtoMapper;

import io.awspring.cloud.sqs.annotation.SqsListener;

@Component
public class SqsPedidoAdapter {

    @Autowired
    private PedidoServicePort orderService;

    @SqsListener("${queue.order-events}")
    public void listen(PedidoEventDto dto) {
        System.out.println("Mensagem recebida: " + dto.getCustomerId());

        orderService.criarPedido(PedidoDtoMapper.toBO(dto));
    }

}