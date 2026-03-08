package com.monk.coupon.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class CouponControllerIntegrationTest {

	@Autowired
	private MockMvc mockMvc;

	@Test
	void testCreateCoupon_Success() throws Exception {
		String json = "{\"type\": \"cart-wise\", \"details\": {\"threshold\": 100, \"discount\": 10}}";

		mockMvc.perform(post("/coupons")
				.contentType(MediaType.APPLICATION_JSON)
				.content(json))
				.andExpect(status().isOk());
	}

	@Test
	void testApplyCoupon_InvalidId_Returns404() throws Exception {
		String cartJson = "{\"cart\": {\"items\": []}}";

		mockMvc.perform(post("/apply-coupon/999")
				.contentType(MediaType.APPLICATION_JSON)
				.content(cartJson))
				.andExpect(status().isNotFound());
	}
}