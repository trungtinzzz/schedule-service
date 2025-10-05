package com.medhub.schedulesvc.config;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@EnableFeignClients(basePackages = "com.medhub.schedulesvc.client")
@Configuration
public class AppConfiguration {

}
