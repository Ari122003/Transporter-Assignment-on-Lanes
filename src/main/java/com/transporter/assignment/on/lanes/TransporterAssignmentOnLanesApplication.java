package com.transporter.assignment.on.lanes;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TransporterAssignmentOnLanesApplication {

	private static final Logger log = LoggerFactory.getLogger(TransporterAssignmentOnLanesApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(TransporterAssignmentOnLanesApplication.class, args);
		log.info("Transporter Assignment on Lanes Application started successfully.");
	}

}
