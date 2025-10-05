package com.medhub.schedulesvc.exception;

import lombok.Getter;

@Getter
public enum ErrorCode {

  DOCTOR_PROFILE_WITH_EMAIL_EXISTED("SCH001", "Doctor profile with email already exists"),

  INTERNAL_SERVER_ERROR("SYS001", "Internal Server Error"),
  VALIDATION_FAILED("SYS002", "Validation failed");

  private final String code;
  private final String message;

  ErrorCode(String code, String message) {
    this.code = code;
    this.message = message;
  }
}