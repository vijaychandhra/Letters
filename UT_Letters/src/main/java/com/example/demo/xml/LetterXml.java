package com.example.demo.xml;

import com.example.demo.models.Letter;

import org.jspecify.annotations.Nullable;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.StepContribution;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.infrastructure.repeat.RepeatStatus;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import org.w3c.dom.*;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import java.security.PublicKey;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;



@Component
public class LetterXml implements Tasklet{
	
	 public static List<Letter> letters = new ArrayList<>();

	@Override
	public @Nullable RepeatStatus execute(StepContribution contribution, ChunkContext chunkContext)
			throws Exception {

		        System.out.println("📂 Reading Letterxml file from resources/UT_files");

		        ClassPathResource resource =
		                new ClassPathResource("UT_files/LetterXml.xml");

		    

		        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		        DocumentBuilder builder = factory.newDocumentBuilder();
		        Document document = builder.parse(resource.getInputStream());

		        NodeList nodeList = document.getElementsByTagName("letter");

		        for (int i = 0; i < nodeList.getLength(); i++) {
		            Element element = (Element) nodeList.item(i);

		            Letter letter = new Letter();
		            letter.setLetterId(
		                    Integer.parseInt(element.getElementsByTagName("letterId").item(0).getTextContent())
		            );
		            letter.setLetterName(
		                    element.getElementsByTagName("letterName").item(0).getTextContent()
		            );
		            letter.setDate(
		                    Date.valueOf(element.getElementsByTagName("date").item(0).getTextContent())
		            );
		            letter.setStatus(
		                    Boolean.parseBoolean(element.getElementsByTagName("status").item(0).getTextContent())
		            );

		            letters.add(letter);
		        }
				

		        // ✅ Store in Job Execution Context
		        chunkContext.getStepContext()
		                .getStepExecution()
		                .getJobExecution()
		                .getExecutionContext()
		                .put("LetterXmlInputFile", letters);

		        System.out.println("✅ XML read successfully. Letters count: " + letters.size());

		        return RepeatStatus.FINISHED;
		    }
	
	
	
}




