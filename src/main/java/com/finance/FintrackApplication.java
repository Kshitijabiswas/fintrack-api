package com.finance;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SpringBootApplication
public class FintrackApplication {
	private static final Logger logger = LoggerFactory.getLogger(FintrackApplication.class);
	public static void main(String[] args) {
		logger.debug("Fin track application is starting ...");
		SpringApplication.run(FintrackApplication.class, args);
		logger.debug("Fin track application has Started ...");
	}

}
