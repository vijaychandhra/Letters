package com.example.demo.xml;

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
public class LetterXmlWriteTasklet implements Tasklet {
	
	

    

   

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

        Path outputFile = outputDir.resolve("letterxml_output.csv");
        
        
        
//        String deleteSql = "DELETE FROM vendor";
//        jdbcTemplate.update(deleteSql);
        
        jdbcTemplate.execute("TRUNCATE TABLE letter");
        
        
        
        
        
        
       

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile.toFile()))) {

            // CSV Header
            writer.write(
                "letter_id,letter_name,date,letter_status"
            );
            writer.newLine();
            
            

            for (Letter letter : LetterXml.letters) {
            	
            	System.out.println(letter.toString());


                // CSV Line (added paid_key before paid_date)
                writer.write(String.format(
                    "%d,%s,%s,%s",
                    letter.getLetterId(),
                    letter.getLetterName(),
                    letter.getDate(),
                    letter.isStatus()
                ));

                writer.newLine();
                
             

                	
                // SQL Insert query with paid_key field added
                String insertQuery = """
                    INSERT INTO letter (
                    letter_id, letter_name, date, status
                    )
                    VALUES (?, ?, ?, ?)
                    """;

                jdbcTemplate.update(insertQuery,
                		letter.getLetterId(),
                        letter.getLetterName(),
                        letter.getDate(),
                        letter.isStatus()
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

