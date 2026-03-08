package com.example.demo.controllers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.example.demo.models.Client;
import com.example.demo.models.Derived;
import com.example.demo.models.Fields;
import com.example.demo.models.LetterFormat;

@RestController
public class Controller {
	@Autowired
	RestTemplate restTemplate;

	LetterFormat letterFormat = new LetterFormat();

	List<Map<String, String>> clientList = new ArrayList<>();
	List<Map<String, String>> derivedList = new ArrayList<>();

	List<Map<String, String>> List2A = new ArrayList<>();
	List<Map<String, String>> ListA = new ArrayList<>();

	String[] fieldNames2A = { "2A_mailcode", "2A_doc_id", "2A_layout_id", "2A_template_id", "2A_create_date",
			"2A_channel", "2A_version", "2A_source" };
	
	List<String> aFieldStrings = new ArrayList<>();

	String a = "'2A%'";
	String aa;

	@Autowired
	LetterController letterController;

	@Autowired
	FieldsController fieldsController;

	List<Fields> clientFields = new ArrayList<>();

	List<Fields> derivedFields = new ArrayList<>();

	@Autowired
	JdbcTemplate jdbcTemplate;

	public void createList() {

	}

	@GetMapping("/main")
	private LetterFormat getFieldAndValues() {

		getAllFields();
		System.out.println(clientFields);
		System.out.println(derivedFields);

		getClientValues(clientFields, 1);
		getDerivedValues(derivedFields);

		set2AFields(get2AFields());
		
		for (String string : fieldNames2A) {

			aFieldStrings.add(string.replace(string.charAt(0), aa.charAt(1)));
		}
		
		System.out.println(getAFields());

		setAFields(getAFields());

		return letterFormat;

	}

	@PostMapping("/set2AFieldsAPI")
	private Map<String, String> set2AFieldsAPI(@RequestBody List<String> list) {
		Map<String, String> map2A = new HashMap<>();

		int i = 0;
		for (String string : list) {
			map2A.put(fieldNames2A[i++], string);
		}

		return map2A;
	}

	private void set2AFields(List<String> list) {
		Map<String, String> map2A = new HashMap<>();
		int i = 0;
		for (String string : list) {
			map2A.put(fieldNames2A[i++], string);
		}
		List2A.add(map2A);
		letterFormat.setFields2A(List2A);
	}
	
	@GetMapping("/get2AFieldsAPI")
	private Map<String, String> get2AFieldsAPI() {
		String query = "SELECT field_value\r\n" +
		        "FROM derived\r\n" +
		        "WHERE field_name IN (\r\n" +
		        "'" + fieldNames2A[0] + "'," +
		        "'" + fieldNames2A[1] + "'," +
		        "'" + fieldNames2A[2] + "'," +
		        "'" + fieldNames2A[3] + "'," +
		        "'" + fieldNames2A[4] + "'," +
		        "'" + fieldNames2A[5] + "'," +
		        "'" + fieldNames2A[6] + "'," +
		        "'" + fieldNames2A[7] + "'" +
		        ");";

		List<String>list =  jdbcTemplate.queryForList(query, String.class);
		
		Map<String, String> map2A = new HashMap<>();

		int i = 0;
		for (String string : list) {
			map2A.put(fieldNames2A[i++], string);
		}

		return map2A;
	

	}
	
	
	
	private List<String> get2AFields() {
		String query = "SELECT field_value\r\n" + "FROM derived\r\n" + "WHERE field_name IN (\r\n"
				+ "  '2A_mailcode',\r\n" + "  '2A_doc_id',\r\n" + "  '2A_layout_id',\r\n" + "  '2A_template_id',\r\n"
				+ "  '2A_create_date',\r\n" + "  '2A_channel',\r\n" + "  '2A_version',\r\n" + "  '2A_source'\r\n"
				+ ");\r\n" + "";
		return jdbcTemplate.queryForList(query, String.class);
	

	}
	
	@GetMapping("/getAFieldsAPI/{c}")
	private Map<String, String> getAFieldsAPI(@PathVariable char c) {
		
		List<String> aFields = new ArrayList<>();
		
		for (String string : fieldNames2A) {

			aFields.add(string.replace(string.charAt(0), c));
		}
		
		System.out.println(aFields);

		String query = "SELECT distinct field_value "
		        + "FROM client "
		        + "WHERE field_name IN ("
		        + "'" + aFields.get(0) + "',"
		        + "'" + aFields.get(1) + "',"
		        + "'" + aFields.get(2) + "',"
		        + "'" + aFields.get(3) + "',"
		        + "'" + aFields.get(4) + "',"
		        + "'" + aFields.get(5) + "',"
		        + "'" + aFields.get(6) + "',"
		        + "'" + aFields.get(7) + "'"
		        + ")";
		

		List<String>list =  jdbcTemplate.queryForList(query, String.class);
		
		
		Map<String, String> mapA = new HashMap<>();
		int i = 0;
		for (String string : list) {
			mapA.put(aFields.get(i++), string);
		}
		
		return mapA;
	}
	

	private List<String> getAFields() {


		String query = "SELECT distinct  field_value " + "FROM client " + "WHERE field_name IN (" + "'"
				+ aFieldStrings.get(0) + "'," + "'" + aFieldStrings.get(1) + "'," + "'" + aFieldStrings.get(2) + "',"
				+ "'" + aFieldStrings.get(3) + "'," + "'" + aFieldStrings.get(4) + "'," + "'" + aFieldStrings.get(5)
				+ "'," + "'" + aFieldStrings.get(6) + "'," + "'" + aFieldStrings.get(7) + "'" + ")";

		// return jdbcTemplate.query(query, new BeanPropertyRowMapper<>(Derived.class));
		return jdbcTemplate.queryForList(query, String.class);
	}

	private void setAFields(List<String> list) {
		Map<String, String> mapA = new HashMap<>();
		int i = 0;
		for (String string : list) {
			mapA.put(aFieldStrings.get(i++), string);
		}
		ListA.add(mapA);
		letterFormat.setFields(ListA);
	}

	@PostMapping("/getClientValues/{accNo}")
	@SuppressWarnings("deprecation")
	private Map<String, String> getClientValuesAPI(@RequestBody List<Fields> clientFields, @PathVariable int accNo) {
		Map<String, String> clientHashMap = new HashMap<>();

		// TODO Auto-generated method stub
		List<String> clientStrings = new ArrayList<>();
		for (Fields field : clientFields) {
			System.out.println(field.toString());

			String query = "select * from client where field_name = ? and acc_no = ?";

			List<Client> client = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(Client.class),
					field.getFieldName(), accNo);
			if (client.size() > 0) {

				for (Client c : client) {
					// clientStrings.add(c.getFieldValue());
					clientHashMap.put(c.getFieldName(), c.getFieldValue());

				}

			}

		}

		return clientHashMap;

	}

	@SuppressWarnings("deprecation")
	private void getClientValues(List<Fields> clientFields, int accNo) {
		Map<String, String> clientHashMap = new HashMap<>();

		// TODO Auto-generated method stub
		List<String> clientStrings = new ArrayList<>();
		for (Fields field : clientFields) {
			System.out.println(field.toString());

			String query = "select * from client where field_name = ? and acc_no = ?";

			List<Client> client = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(Client.class),
					field.getFieldName(), 1);
			if (client.size() > 0) {

				for (Client c : client) {
					// clientStrings.add(c.getFieldValue());
					clientHashMap.put(c.getFieldName(), c.getFieldValue());

				}

				// System.out.println(client.toString());

			}

		}

		// letterFormat.setClientFields(clientStrings);
		clientList.add(clientHashMap);
		letterFormat.setClientFields(clientList);

	}

	private void getDerivedValues(List<Fields> derivedFields) {
		Map<String, String> derivedHashMap = new HashMap<>();
		// List<String> derivedStrings = new ArrayList<>();

		for (Fields fields : derivedFields) {
			String query = "select * from derived where field_name = ? ";

			List<Derived> derived = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(Derived.class),
					fields.getFieldName());

			if (derived.size() > 0) {
				for (Derived d : derived) {
					// derivedStrings.add(d.getFieldValue());
					derivedHashMap.put(d.getFieldName(), d.getFieldValue());

				}
			}
			// System.out.println(derived.toString());

		}

		// letterFormat.setDerivedFields(derivedStrings);
		derivedList.add(derivedHashMap);

		letterFormat.setDerivedFields(derivedList);

	}

	@PostMapping("/getDerivedValues")
	private Map<String, String> getDerivedValuesAPI(@RequestBody List<Fields> derivedFields) {
		Map<String, String> derivedHashMap = new HashMap<>();

		for (Fields fields : derivedFields) {
			String query = "select * from derived where field_name = ? ";

			List<Derived> derived = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(Derived.class),
					fields.getFieldName());

			if (derived.size() > 0) {
				for (Derived d : derived) {
					derivedHashMap.put(d.getFieldName(), d.getFieldValue());

				}
			}

		}

		return derivedHashMap;

	}
	
	
	@PostMapping("/getAllDerivedValues")
	private Map<String, String> getAllDerivedValuesAPI(@RequestBody List<String> derivedFields) {
		Map<String, String> derivedHashMap = new HashMap<>();

		for (String string : derivedFields) {
			String query = "select * from derived where field_name = ? ";

			List<Derived> derived = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(Derived.class),
					string);

			if (derived.size() > 0) {
				for (Derived d : derived) {
					derivedHashMap.put(d.getFieldName(), d.getFieldValue());
					
					System.out.println();
					System.out.println(d.getFieldName()+ "  -------------->  "+ d.getFieldValue());
					System.out.println();

				}
			}

		}

		return derivedHashMap;

	}
	
	
	
	
	
	
	

	private void getAllFields() {

		letterFormat.setLetterName("Offer Letter");

		String string = "http://localhost:8080/getid/{offerletter}";

		int id = restTemplate.getForObject(string, Integer.class, letterFormat.getLetterName());

		letterFormat.setLetterId(id);

		List<Fields> fields = fieldsController.getListOfFields(id);
		Fields field = fields.get(0);

		char c = field.getFieldName().charAt(0);
		// System.out.println(c);

		char b[] = new char[5];
		b = a.toCharArray();

		b[1] = c;
		aa = new String(b);

		for (Fields f : fields) {
			System.out.println(f.toString());

			if (f.getFieldType().equals("CLIENT")) {
				System.out.println(f.getFieldType());
				clientFields.add(f);

			} else {
				System.out.println(f.getFieldType());
				derivedFields.add(f);
			}
		}

	}

}
