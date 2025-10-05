package com.medhub.schedulesvc.consumer.patientprofile;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.medhub.schedulesvc.consumer.BaseMessageConsumer;
import com.medhub.schedulesvc.event.Event;
import com.medhub.schedulesvc.event.PatientProfileEvent;
import com.medhub.schedulesvc.event.PatientProfileEventType;
import com.medhub.schedulesvc.mapper.PatientProfileMapper;
import com.medhub.schedulesvc.repository.MedicalProfileRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

@Log4j2
@RequiredArgsConstructor
@Component("schedule-patient-profile-message-consumer")
public class PatientProfileMessageConsumer extends BaseMessageConsumer<Event<PatientProfileEvent>> {

  @Value("${spring.cloud.name.rabbit.queue.patient-profile-queue}")
  private String queueName;

  private final JavaType javaType = TypeFactory.defaultInstance().constructParametricType(Event.class, PatientProfileEvent.class);

  private final MedicalProfileRepository medicalProfileRepository;

  private final PatientProfileMapper patientProfileMapper;

  @Override
  protected void processMessage(Event<PatientProfileEvent> payload, Message<String> message) {
    log.info("Processing message from {} with id {}", getQueueName(), payload.getEventId());

    processPatientProfileEvent(payload);

    log.info("Finished processing message from {} with id: {}", getQueueName(), payload.getEventId());
  }

  @Override
  protected String getQueueName() {
    return queueName;
  }

  @Override
  protected JavaType getMessageType() {
    return javaType;
  }

  private void processPatientProfileEvent(Event<PatientProfileEvent> event) {
    var profileData = event.getData();
    if (event.getEventType().equals(PatientProfileEventType.PATIENT_PROFILE_CREATED.toString())) {
      medicalProfileRepository.save(patientProfileMapper.toMedicalProfileEntity(profileData));
    } else if (event.getEventType().equals(PatientProfileEventType.PATIENT_PROFILE_UPDATED.toString())) {
      if(!medicalProfileRepository.existsById(profileData.getProfileId())) {
        log.error("Patient profile id {} does not exist", profileData.getProfileId());
        return;
      }

      medicalProfileRepository.save(patientProfileMapper.toMedicalProfileEntity(profileData));
    } else {
      log.error("patient-profile-event with type {} is not supported", event.getEventType());
    }
  }
}
