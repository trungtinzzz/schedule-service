package com.medhub.schedulesvc.consumer;

import java.util.function.Consumer;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;

public interface BaseEventConsumer extends Consumer<Message<String>> {

  default void ack(Message<String> message) {
    var acknowledgement = message.getHeaders()
        .get(KafkaHeaders.ACKNOWLEDGMENT, Acknowledgment.class);
    if (acknowledgement != null) {
      acknowledgement.acknowledge();
    }
  }
}

