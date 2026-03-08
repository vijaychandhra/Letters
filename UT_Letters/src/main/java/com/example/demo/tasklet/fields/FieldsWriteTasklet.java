package com.example.demo.tasklet.fields;

import org.jspecify.annotations.Nullable;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.StepContribution;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.infrastructure.repeat.RepeatStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import com.example.demo.models.Fields;
import com.example.demo.models.Letter;
import com.example.demo.services.Services;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
@Component
public class FieldsWriteTasklet implements Tasklet {
	
	

    

   

    @Autowired
    JdbcTemplate jdbcTemplate;

    

    @Override
    public RepeatStatus execute(StepContribution contribution, ChunkContext chunkContext) throws Exception {
        System.out.println("📤 Writing letter data...");

        // Step 1: Ensure output folder exists
        Path outputDir = Paths.get("src/main/resources/UT_files");
        if (!Files.exists(outputDir)) {
            Files.createDirectories(outputDir);
        }

        Path outputFile = outputDir.resolve("Fields_output.csv");
        
        
        
//        String deleteSql = "DELETE FROM vendor";
//        jdbcTemplate.update(deleteSql);
        
        jdbcTemplate.execute("TRUNCATE TABLE fields");
        
       

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile.toFile()))) {

            // CSV Header
            writer.write(
                "field_id,letter_id,field_name,field_type"
            );
            writer.newLine();

            for (Fields fields : Services.fieldsObjList) {
            	
            	System.out.println(fields.toString());


                // CSV Line (added paid_key before paid_date)
                writer.write(String.format(
                    "%d,%d,%s,%s",
                    fields.getFieldId(),fields.getLetterId(),fields.getFieldName(),fields.getFieldType()
                    
                 
                ));

                writer.newLine();
                
             

                	
                // SQL Insert query with paid_key field added
                String insertQuery = """
                    INSERT INTO fields (
                    field_id,letter_id,field_name,field_type
                    )
                    VALUES (?, ?, ?, ?)
                    """;

                jdbcTemplate.update(insertQuery,
                		fields.getFieldId(),fields.getLetterId(),fields.getFieldName(),fields.getFieldType()
                );
            }
            

            System.out.println("✅ File written successfully at: " + outputFile.toAbsolutePath());
        } catch (IOException e) {
            System.err.println("❌ Error writing CSV file: " + e.getMessage());
            throw e;
        }
		return null;

   


}
}

