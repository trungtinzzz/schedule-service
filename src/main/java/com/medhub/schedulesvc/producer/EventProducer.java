package com.medhub.schedulesvc.producer;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.medhub.schedulesvc.dto.event.Event;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.messaging.support.MessageBuilder;

@Log4j2
public abstract class EventProducer<T> {

  @Autowired
  private StreamBridge streamBridge;

  @Autowired
  private ObjectMapper objectMapper;

  public final void publishEvent(T payload, String eventType) {
    var event = buildEvent(payload, eventType);
    log.info("Publishing {} event with id: {}", withChannel(), event.getEventId());
    try {
      String jsonPayload = objectMapper.writeValueAsString(event);
      streamBridge.send(withChannel(),
          MessageBuilder.withPayload(jsonPayload).build());
    } catch (JsonProcessingException e) {
      log.error("Failed to serialize event to JSON: {}", event, e);
      throw new RuntimeException("Failed to serialize event", e);
    }
  }

  protected abstract String withChannel();

  protected abstract Event<T> buildEvent(T payload, String eventType);
}
