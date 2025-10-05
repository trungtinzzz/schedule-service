package com.medhub.schedulesvc.client;

import com.medhub.schedulesvc.dto.auth.CreateAuthProfileRequest;
import com.medhub.schedulesvc.dto.auth.CreateAuthProfileResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "auth-service", url = "${auth.service.url}")
public interface AuthServiceClient {

  @PostMapping("/auth/create")
  CreateAuthProfileResponse createAuthProfile(@RequestBody CreateAuthProfileRequest authRequest);
}