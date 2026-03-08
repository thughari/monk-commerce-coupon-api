package com.monk.coupon.strategy;

import com.fasterxml.jackson.databind.JsonNode;
import com.monk.coupon.dto.Cart;
import com.monk.coupon.dto.CartItem;
import org.springframework.stereotype.Service;

@Service
public class CartWiseStrategy implements CouponStrategy {

	@Override
	public String getType() {
		return "cart-wise";
	}

	@Override
	public boolean isApplicable(Cart cart, JsonNode details) {
		return calculateDiscount(cart, details) > 0;
	}

	@Override
	public double calculateDiscount(Cart cart, JsonNode details) {
		double threshold = details.get("threshold").asDouble();
		double discountPercent = details.get("discount").asDouble();
		double subtotal = cart.getItems().stream()
				.mapToDouble(i -> i.getPrice() * i.getQuantity())
				.sum();

		return subtotal > threshold ? subtotal * (discountPercent / 100) : 0;
	}

	@Override
	public void apply(Cart cart, JsonNode details) {
		double totalDiscount = calculateDiscount(cart, details);
		if (totalDiscount <= 0) return;

		double subtotal = cart.getItems().stream()
				.mapToDouble(i -> i.getPrice() * i.getQuantity())
				.sum();

		for (CartItem item : cart.getItems()) {
			double itemTotal = item.getPrice() * item.getQuantity();
			item.setTotal_discount(totalDiscount * (itemTotal / subtotal));
		}
	}
}