package com.monk.coupon.strategy;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.monk.coupon.dto.Cart;
import com.monk.coupon.dto.CartItem;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class CouponStrategyTest {
	private final ObjectMapper mapper = new ObjectMapper();

	@Test
	void testCartWiseDiscount_AboveThreshold() throws Exception {
		CartWiseStrategy strategy = new CartWiseStrategy();
		var details = mapper.readTree("{\"threshold\": 100, \"discount\": 10}");

		Cart cart = new Cart();
		cart.setItems(List.of(new CartItem(1L, 1, 150.0, 0)));

		double discount = strategy.calculateDiscount(cart, details);
		assertEquals(15.0, discount);
	}

	@Test
	void testProductWiseDiscount_CorrectProduct() throws Exception {
		ProductWiseStrategy strategy = new ProductWiseStrategy();
		var details = mapper.readTree("{\"product_id\": 1, \"discount\": 20}");

		Cart cart = new Cart();
		cart.setItems(List.of(new CartItem(1L, 2, 50.0, 0)));

		double discount = strategy.calculateDiscount(cart, details);
		assertEquals(20.0, discount);
	}

	@Test
	void testBxGyLogic_RepetitionLimit() throws Exception {
		BxGyStrategy strategy = new BxGyStrategy();
		var details = mapper.readTree("{" +
				"\"buy_products\": [{\"product_id\": 1, \"quantity\": 3}]," +
				"\"get_products\": [{\"product_id\": 3, \"quantity\": 1}]," +
				"\"repition_limit\": 2" +
				"}");

		Cart cart = new Cart();
		cart.setItems(new ArrayList<>(List.of(
				new CartItem(1L, 9, 50.0, 0),
				new CartItem(3L, 2, 25.0, 0)
				)));

		double discount = strategy.calculateDiscount(cart, details);
		assertEquals(50.0, discount);
	}
}