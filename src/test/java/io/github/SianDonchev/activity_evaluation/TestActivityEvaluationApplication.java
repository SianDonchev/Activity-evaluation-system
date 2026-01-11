package io.github.SianDonchev.activity_evaluation;

import org.springframework.boot.SpringApplication;

public class TestActivityEvaluationApplication {

	public static void main(String[] args) {
		SpringApplication.from(ActivityEvaluationApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
