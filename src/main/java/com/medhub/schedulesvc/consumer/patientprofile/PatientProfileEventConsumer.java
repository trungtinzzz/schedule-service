package com.medhub.schedulesvc.consumer.patientprofile;

import com.medhub.schedulesvc.consumer.BaseEventConsumer;
import com.medhub.schedulesvc.producer.MessageProducer;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

@Log4j2
@RequiredArgsConstructor
@Component("schedule-patient-profile-event-consumer")
public class PatientProfileEventConsumer implements BaseEventConsumer {

  @Value("${spring.cloud.name.rabbit.queue.patient-profile-queue}")
  private String queueName;

  @Value("${spring.cloud.name.kafka.topic.patient-profile-topic}")
  private String topicName;

  private final MessageProducer messageProducer;

  @Override
  public void accept(Message<String> event) {
    try {
      messageProducer.sendMessage("schedule-patient-profile-queue-out-0", event.getPayload());
      ack(event);
      log.info("Received event from topic: {}", topicName);
    } catch (Exception e) {
      log.error("Error processing event from {}: {}", topicName, e.getMessage(), e);
      throw e;
    }
  }
}
