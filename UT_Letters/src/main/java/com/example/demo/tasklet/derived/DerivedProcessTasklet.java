package com.example.demo.tasklet.derived;

import org.jspecify.annotations.Nullable;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.StepContribution;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.infrastructure.repeat.RepeatStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.example.demo.services.Services;

import java.nio.file.Files;
import java.nio.file.Path;
import java.security.PrivateKey;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class DerivedProcessTasklet implements Tasklet {
	
@Autowired	
Services services;

    
	@SuppressWarnings("unchecked")
	@Override
	public RepeatStatus execute(StepContribution contribution, ChunkContext chunkContext) throws Exception {

		
		List<String> inputFile =
		        (List<String>) chunkContext.getStepContext()
		                .getStepExecution()
		                .getJobExecution()      // ✅ JOB context
		                .getExecutionContext()
		                .get("DerivedInputFile");


	    if (inputFile == null) {
	        throw new IllegalStateException("FILE not found in ExecutionContext");
	    }

	    System.out.println("⚙️ Processing Derived records: " + inputFile.size());

	    List<String> upperCaseLines = inputFile.stream()
	            .map(String::toUpperCase)
	            .collect(Collectors.toList());
	    
	    
	    
	    services.CreateDerivedObj(upperCaseLines);



	    System.out.println("✅ Processing Completed");

	    return RepeatStatus.FINISHED;
	}


	

}
