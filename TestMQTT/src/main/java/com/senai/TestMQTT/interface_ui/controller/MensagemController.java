package com.senai.TestMQTT.interface_ui.controller;


import com.rafaelcosta.spring_mqttx.domain.annotation.MqttPayload;
import com.rafaelcosta.spring_mqttx.domain.annotation.MqttPublisher;
import com.rafaelcosta.spring_mqttx.domain.annotation.MqttSubscriber;
import com.senai.TestMQTT.application.dto.MensagemRestDTO;
import com.senai.TestMQTT.application.service.MensagemService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/mensagens")
@RequiredArgsConstructor
public class MensagemController {

    private final MensagemService mensagemService;


@PostMapping
@MqttPublisher("topico/mensagem")
public MensagemRestDTO enviarMensagem(@RequestBody MensagemRestDTO mensagemRestDTO){
    return mensagemService.enviarMensagem(mensagemRestDTO);
}

@MqttSubscriber("topico/mensagem/mqtt")
    public void recceberMensagem(@MqttPayload MensagemRestDTO mensagemRestDTO){

    }
}
