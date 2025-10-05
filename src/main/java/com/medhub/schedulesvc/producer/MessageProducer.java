package com.medhub.schedulesvc.producer;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Component;

@Log4j2
@Component
@RequiredArgsConstructor
public class MessageProducer {

  private final StreamBridge streamBridge;

  public void sendMessage(String queueName, String message) {
    try {
      streamBridge.send(queueName, message);
    } catch (Exception e) {
      log.error("Failed to send message to queue: {}", queueName, e);
      throw new RuntimeException("Failed to send message", e);
    }
  }
}