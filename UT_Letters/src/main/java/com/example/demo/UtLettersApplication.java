package com.example.demo;

import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.parameters.JobParameters;
import org.springframework.batch.core.job.parameters.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class UtLettersApplication implements CommandLineRunner {
	
	@SuppressWarnings("removal")
	@Autowired
	JobLauncher jobLauncher;
	
	@Autowired
	Job job1;
	
	@Autowired
	Job job2;
	
	@Autowired
	Job job3;
	
	@Autowired
	Job job4;
	
	@Autowired
	Job job5;

	public static void main(String[] args) {
		SpringApplication.run(UtLettersApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		 JobParameters params1 = new JobParametersBuilder()
	                .addLong("time", System.currentTimeMillis())
	                .toJobParameters();
		 
		
//		 jobLauncher.run(job1, params1);
//		 jobLauncher.run(job2, params1);
//		 jobLauncher.run(job3, params1);
//		 jobLauncher.run(job4, params1);
		 
		 
	//	 jobLauncher.run(job5, params1);
		
	}

}
