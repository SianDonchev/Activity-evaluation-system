package io.github.SianDonchev.activity;

import org.springframework.boot.SpringApplication;

public class TestActivityEvaluationApplication {

	public static void main(String[] args) {
		SpringApplication.from(ActivityEvaluationApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
