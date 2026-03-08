package com.example.demo.services;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import com.example.demo.models.Client;
import com.example.demo.models.Fields;
import com.example.demo.models.LetterFormat;

@Component
public class Services {

public static LetterFormat letterFormat = new LetterFormat();

String[] fieldNames2A = {
	    "2A_MAILCODE",
	    "2A_DOC_ID",
	    "2A_LAYOUT_ID",
	    "2A_TEMPLATE_ID",
	    "2A_CREATE_DATE",
	    "2A_CHANNEL",
	    "2A_VERSION",
	    "2A_SOURCE"
	};

	String a = "'2A%'";
	char c;

	List<String> allDerivedFieldNamesList = new ArrayList<>();
	
	public static List<Fields> clientFields = new ArrayList<>();

	public static List<Fields> derivedFields = new ArrayList<>();
	
	List<Map<String, String>> clientList = new ArrayList<>();
	List<Map<String, String>> derivedList = new ArrayList<>();

	@Autowired
	RestTemplate restTemplate;

	public RestTemplate getRestTemplate() {
		return restTemplate;
	}

	public void setRestTemplate(RestTemplate restTemplate) {
		this.restTemplate = restTemplate;
	}

	public void setLetterName(String letterName) {

		letterFormat.setLetterName(letterName);

	}

	public void getLetterId() {

		String string = "http://localhost:8080/getid/{offerletter}";

		int id = restTemplate.getForObject(string, Integer.class, letterFormat.getLetterName());

		letterFormat.setLetterId(id);

	}

	public void getAllFileds() {

		String string2 = "http://localhost:8080/getlistoffields/{id}";

		Fields[] array = restTemplate.getForObject(string2, Fields[].class, letterFormat.getLetterId());

		//System.out.println(array);

		//List<Fields> list = Arrays.asList(array);
		processing(array[0]);
		
		c = array[0].getFieldName().charAt(0);

		for (int i=0;i<array.length;i++) {
			System.out.println("Fields"+array[i]);

			if (array[i].getFieldType().equals("CLIENT")) {
				clientFields.add(array[i]);}

			 else {
				derivedFields.add(array[i]);
				allDerivedFieldNamesList.add(array[i].getFieldName());
				
			}
		}
		


	}

	public void processing(Fields field) {

		char c = field.getFieldName().charAt(0);

		char b[] = new char[5];
		b = a.toCharArray();

		b[1] = c;
		String aa = new String(b);

	}
	
	public void getClientValues( ) {
		String string="http://localhost:8080/getClientValues/{accNo}";
	Map<String, String> map=	restTemplate.postForObject(string,clientFields,Map.class,1);
	clientList.add(map); 
	letterFormat.setClientFields(clientList);
	
	System.out.println(derivedFields);
	
	
		
	}
	
	public void getDerivedValues() {
		String string="http://localhost:8080/getDerivedValues";
		
		Map<String, String> map = restTemplate.postForObject(string, derivedFields,Map.class);
		
		
		
		derivedList.add(map);
		letterFormat.setDerivedFields(derivedList);
		
	}
	
	
	public void getAllDerivedValues() {
		
		List<String> fieldNamesA= new ArrayList<>();
		
		for(String string:  fieldNames2A) {
			String s=string.replace(string.charAt(0), c);
			allDerivedFieldNamesList.add(string);
		allDerivedFieldNamesList.add(s);
		fieldNamesA.add(s);

		}
		System.out.println("derived list"+allDerivedFieldNamesList);
		
		
		String string="http://localhost:8080/getAllDerivedValues";
		
		Map<String, String> map = restTemplate.postForObject(string, allDerivedFieldNamesList,Map.class);
		
		System.out.println(map);
		
		Map<String, String> map2A = new HashMap<>();
		
		Map<String, String> mapA = new HashMap<>();

		for (String s : fieldNames2A) {
		    if (map.containsKey(s)) {
		       map2A.put(s,map.get(s));
		       map.remove(s);
		    }
		}
		for(String s:fieldNamesA) {
			System.out.println("stringA"+s);
			if( map.containsKey(s)) {
				mapA.put(s, map.get(s));
				map.remove(s);
			}
		}
		

		
		
		derivedList.add(map);
		letterFormat.setDerivedFields(derivedList);
		
		List<Map<String, String>> list2A = new ArrayList<>();
		
		List<Map<String, String>> listA = new ArrayList<>();
		
		list2A.add(map2A);
		
		listA.add(mapA);
		
		letterFormat.setFields2A(list2A);
		
		letterFormat.setFields(listA);
		
		
	}
	
	
	
	
public void get2AFields() {
		
		
		String string="http://localhost:8080/get2AFieldsAPI";
		
		Map<String, String> map= restTemplate.getForObject(string, Map.class);
		
		List<Map<String, String>> list = new ArrayList<>();
		
		 list.add(map);
		 
		 letterFormat.setFields2A(list);
		
	}



public void getAFields(char c) {

    String url = "http://localhost:8080/getAFieldsAPI/{c}";

    try {
        Map<String, String> map =
                restTemplate.getForObject(url, Map.class, c);

        if (map == null || map.isEmpty()) {
            throw new IllegalStateException("Empty response from getAFieldsAPI");
        }

        List<Map<String, String>> list = new ArrayList<>();
        list.add(map);

        letterFormat.setFields(list);

    } catch (HttpClientErrorException e) {
        // 4xx errors
        System.err.println("Client error: " + e.getStatusCode());

    } catch (HttpServerErrorException e) {
        // 5xx errors
        System.err.println("Server error: " + e.getStatusCode());

    } catch (ResourceAccessException e) {
        // Connection timeout / server down
        System.err.println("API not reachable");

    } catch (RestClientException e) {
        // JSON parsing / other REST issues
        System.err.println("REST error: " + e.getMessage());

    } catch (Exception e) {
        // Fallback
        System.err.println("Unexpected error: " + e.getMessage());
    }
}



	
	
	
	
	
	

}
