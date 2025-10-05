package com.medhub.schedulesvc.consumer;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.function.Consumer;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.Message;

@Log4j2
public abstract class BaseMessageConsumer<T> implements Consumer<Message<String>> {

  @Autowired
  private ObjectMapper objectMapper;

  @Override
  public void accept(Message<String> message) {
    try {
      String payload = message.getPayload();

      T deserializedMessage = deserializePayload(payload, getMessageType());
      processMessage(deserializedMessage, message);
    } catch (Exception e) {
      log.error("Failed to process message");
      handleError(message, e);
    }
  }

  protected void handleError(Message<String> message, Exception e) {
    log.error("Error handling not implemented for message");
  }

  protected T deserializePayload(String payload, JavaType javaType) {
    try {
      return objectMapper.readValue(payload, javaType);
    } catch (Exception e) {
      log.error("Failed to deserialize payload: {} to class: {}", payload, javaType.getClass(), e);
      throw new RuntimeException("Failed to deserialize message payload", e);
    }
  }

  protected abstract String getQueueName();

  protected abstract void processMessage(T payload, Message<String> message);

  protected abstract JavaType getMessageType();

}