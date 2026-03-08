package com.example.demo.tasklet.derived;

import org.jspecify.annotations.Nullable;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.StepContribution;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.infrastructure.repeat.RepeatStatus;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

@Component
public class DerivedReadTasklet implements Tasklet {

    @Override
    public RepeatStatus execute(StepContribution contribution, ChunkContext chunkContext) throws Exception {

        System.out.println("📂 Reading file from resources/UT Files");

        // ✅ Read file from resources/input
        ClassPathResource resource =
                new ClassPathResource("UT_files/Derived.csv");

        List<String> fileLines = new ArrayList<>();

        try (BufferedReader reader =
                     new BufferedReader(new InputStreamReader(resource.getInputStream()))) {

            String line;
            while ((line = reader.readLine()) != null) {
                fileLines.add(line);
            }
        }

        // ✅ Store in Step Execution Context (ChunkContext)
     // Store in Job Execution Context
        chunkContext.getStepContext()
                .getStepExecution()
                .getJobExecution()
                .getExecutionContext()
                .put("DerivedInputFile", fileLines);


        System.out.println("✅ File read successfully. Lines count: " + fileLines.size());

        return RepeatStatus.FINISHED;
    }

	
}
