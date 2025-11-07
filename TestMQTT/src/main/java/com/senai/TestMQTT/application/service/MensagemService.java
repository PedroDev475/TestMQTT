package com.senai.TestMQTT.application.service;

import com.rafaelcosta.spring_mqttx.domain.annotation.MqttPublisher;
import com.senai.TestMQTT.application.dto.MensagemRestDTO;
import org.springframework.stereotype.Service;

@Service
public class MensagemService {

    @MqttPublisher("topico/mensagem")
    public MensagemRestDTO enviarMensagem(MensagemRestDTO mensagemRestDTO) {
        return mensagemRestDTO;
    }
}

