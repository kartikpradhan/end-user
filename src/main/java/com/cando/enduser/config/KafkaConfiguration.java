package com.cando.enduser.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.KafkaListener;

import com.cando.enduser.constant.AppConstant;

@Configuration
public class KafkaConfiguration {
	
	@KafkaListener(topics = AppConstant.KAFKA_TOPIC_NAME, groupId = "groupId")
	public void getLiveLocation(String value) {
		System.out.println(value);
	}

}
