package com.api.account.test;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.jayway.jsonpath.JsonPath;

@SpringBootTest
@AutoConfigureMockMvc
public class AccountControllerTest {

	@Autowired
	private MockMvc mockMvc;
	
	@Test
	void testTransferSuccess() throws Exception {
		
		String request = "{\"fromAccount\": \"A\", \"toAccount\": \"B\", \"amount\": 100.0}";
		mockMvc.perform(post("/accounts/transfer")
                .contentType(MediaType.APPLICATION_JSON)
                .content(request))
                .andExpect(status().isOk());
	}
	
	@Test
	void testTransferFailure() throws Exception {
		
		String request = "{\"fromAccount\": \"A\", \"toAccount\": \"B\", \"amount\": 2000000.0}";
		mockMvc.perform(post("/accounts/transfer")
                .contentType(MediaType.APPLICATION_JSON)
                .content(request))
                .andExpect(status().isBadRequest());
	}
	
	@Test
	void testGetAccount() throws Exception {
		mockMvc.perform(get("/accounts/A")
				.contentType(MediaType.APPLICATION_JSON))
		.andExpect(status().isOk())
		.andExpect(jsonPath("$.accountId").value("1001"))
		.andExpect(jsonPath("$.accBal").value(10000.0));
	}
}
