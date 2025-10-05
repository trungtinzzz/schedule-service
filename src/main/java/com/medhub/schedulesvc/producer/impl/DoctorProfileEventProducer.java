package com.medhub.schedulesvc.producer.impl;

import com.medhub.schedulesvc.dto.event.DoctorProfileEvent;
import com.medhub.schedulesvc.dto.event.Event;
import com.medhub.schedulesvc.producer.EventProducer;
import java.time.LocalDateTime;
import java.util.UUID;
import org.springframework.stereotype.Component;

@Component("doctor-profile-event-producer")
public class DoctorProfileEventProducer extends EventProducer<DoctorProfileEvent> {

  private static final String DOCTOR_PROFILE_EVENT = "doctor-profile-event-producer-out";

  @Override
  protected Event<DoctorProfileEvent> buildEvent(DoctorProfileEvent doctorProfileEvent, String eventType) {
    return Event.<DoctorProfileEvent>builder()
        .eventId(UUID.randomUUID().toString())
        .timestamp(LocalDateTime.now())
        .eventType(eventType)
        .data(doctorProfileEvent)
        .build();
  }

  @Override
  protected String withChannel() {
    return DOCTOR_PROFILE_EVENT;
  }

}
