package com.example.demo.batchconfig;

import org.springframework.batch.core.configuration.support.DefaultBatchConfiguration;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

import com.example.demo.tasklet.fields.FieldsReadTasklet;
import com.example.demo.tasklet.Client.ClientProcessTasklet;
import com.example.demo.tasklet.Client.ClientReadTasklet;
import com.example.demo.tasklet.Client.ClientWriteTasklet;
import com.example.demo.tasklet.derived.DerivedProcessTasklet;
import com.example.demo.tasklet.derived.DerivedReadTasklet;
import com.example.demo.tasklet.derived.DerivedWriteTasklet;
import com.example.demo.tasklet.fields.FieldsProcessTasklet;
import com.example.demo.tasklet.fields.FieldsWriteTasklet;
import com.example.demo.tasklet.letter.LetterProcessTasklet;
import com.example.demo.tasklet.letter.LetterReadTasklet;
import com.example.demo.tasklet.letter.LetterWriteTasklet;
import com.example.demo.xml.LetterXml;
import com.example.demo.xml.LetterXmlWriteTasklet;

@Configuration
public class BatchConfig extends DefaultBatchConfiguration {

  

	protected PlatformTransactionManager getTransactionManager() {
		return super.getTransactionManager();
	}

	@Bean
	public Job job1(JobRepository jobRepository, Step step1, Step step2, Step step3) {
		System.out.println("job1");
		return new JobBuilder("Job1", jobRepository).start(step1).next(step2).next(step3).build();

	}

	@Bean
	public Job job2(JobRepository jobRepository, Step step4, Step step5, Step step6) {
		System.out.println("job2");
		return new JobBuilder("Job2", jobRepository).start(step4).next(step5).next(step6).build();

	}
    
	@Bean
	public Job job3(JobRepository jobRepository,Step step7,Step step8,Step step9) {
		System.out.println("job3");
		return new JobBuilder("Job3", jobRepository).start(step7).next(step8).next(step9).build();
		
	}
	
	@Bean
	public Job job4(JobRepository jobRepository,Step step10,Step step11,Step step12) {
		System.out.println("job4");
		return new JobBuilder("Job4", jobRepository).start(step10).next(step11).next(step12).build();
		
	}
	
	
	@Bean
	public Job job5(JobRepository jobRepository,Step step13,Step step14) {
		System.out.println("job5");
		return new JobBuilder("Job5", jobRepository).start(step13).next(step14).build();
		
	}
	

	@Bean
	public Step step1(JobRepository jobRepository, PlatformTransactionManager transactionManager,
			LetterReadTasklet tasklet) {
		System.out.println("LetterReadTasklet");
		return new StepBuilder("step1", jobRepository).tasklet(tasklet, transactionManager).build();
	}

	@Bean
	public Step step2(JobRepository jobRepository, PlatformTransactionManager transactionManager,
			LetterProcessTasklet tasklet) {
		System.out.println("LetterProcessTasklet");
		return new StepBuilder("step2", jobRepository).tasklet(tasklet, transactionManager).build();
	}

	@Bean
	public Step step3(JobRepository jobRepository, PlatformTransactionManager transactionManager,
			LetterWriteTasklet tasklet) {
		System.out.println("LetterWriteTasklet");
		return new StepBuilder("step3", jobRepository).tasklet(tasklet, transactionManager).build();
	}

	@Bean
	public Step step4(JobRepository jobRepository, PlatformTransactionManager transactionManager,
			FieldsReadTasklet tasklet) {
		System.out.println("FieldReadTasklet");
		return new StepBuilder("step4", jobRepository).tasklet(tasklet, transactionManager).build();
	}

	@Bean
	public Step step5(JobRepository jobRepository, PlatformTransactionManager transactionManager,
			FieldsProcessTasklet tasklet) {
		System.out.println("FieldProcessTasklet");
		return new StepBuilder("step5", jobRepository).tasklet(tasklet, transactionManager).build();
	}

	@Bean
	public Step step6(JobRepository jobRepository, PlatformTransactionManager transactionManager,
			FieldsWriteTasklet tasklet) {
		System.out.println("FieldWriteTasklet");
		return new StepBuilder("step6", jobRepository).tasklet(tasklet, transactionManager).build();
	}

	@Bean
	public Step step7(JobRepository jobRepository, PlatformTransactionManager transactionManager,
			ClientReadTasklet tasklet) {
		System.out.println("ClientReadTasklet");
		return new StepBuilder("step7", jobRepository).tasklet(tasklet, transactionManager).build();
	}
	
	@Bean
	public Step step8(JobRepository jobRepository, PlatformTransactionManager transactionManager,
			ClientProcessTasklet tasklet) {
		System.out.println("ClientProcessTasklet");
		return new StepBuilder("step8", jobRepository).tasklet(tasklet, transactionManager).build();
	}

	@Bean
	public Step step9(JobRepository jobRepository, PlatformTransactionManager transactionManager,
			ClientWriteTasklet tasklet) {
		System.out.println("ClientWriteTasklet");
		return new StepBuilder("step9", jobRepository).tasklet(tasklet, transactionManager).build();
	}
	
	

	@Bean
	public Step step10(JobRepository jobRepository, PlatformTransactionManager transactionManager,
			DerivedReadTasklet tasklet) {
		System.out.println("DerivedReadTasklet");
		return new StepBuilder("step10", jobRepository).tasklet(tasklet, transactionManager).build();
	}
	
	@Bean
	public Step step11(JobRepository jobRepository, PlatformTransactionManager transactionManager,
			DerivedProcessTasklet tasklet) {
		System.out.println("DerivedProcessTasklet");
		return new StepBuilder("step11", jobRepository).tasklet(tasklet, transactionManager).build();
	}

	@Bean
	public Step step12(JobRepository jobRepository, PlatformTransactionManager transactionManager,
			DerivedWriteTasklet tasklet) {
		System.out.println("DerivedWriteTasklet");
		return new StepBuilder("step12", jobRepository).tasklet(tasklet, transactionManager).build();
	}
	
	@Bean
	public Step step13(JobRepository jobRepository, PlatformTransactionManager transactionManager,LetterXml taskLetterXml) {
		return new StepBuilder(jobRepository).tasklet(taskLetterXml,transactionManager).build();
	}
	
	@Bean
	public Step step14(JobRepository jobRepository, PlatformTransactionManager transactionManager,LetterXmlWriteTasklet letterXmlWriteTasklet) {
		return new StepBuilder(jobRepository).tasklet(letterXmlWriteTasklet,transactionManager).build();
	}
	
	
	
	
	
	
	

}
