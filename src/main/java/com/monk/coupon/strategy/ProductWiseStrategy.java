package com.monk.coupon.strategy;

import com.fasterxml.jackson.databind.JsonNode;
import com.monk.coupon.dto.Cart;
import com.monk.coupon.dto.CartItem;
import org.springframework.stereotype.Service;

@Service
public class ProductWiseStrategy implements CouponStrategy {

	@Override
	public String getType() {
		return "product-wise";
	}

	@Override
	public boolean isApplicable(Cart cart, JsonNode details) {
		Long targetId = details.get("product_id").asLong();
		return cart.getItems().stream()
				.anyMatch(item -> item.getProduct_id().equals(targetId));
	}

	@Override
	public double calculateDiscount(Cart cart, JsonNode details) {
		Long targetId = details.get("product_id").asLong();
		double discountPercent = details.get("discount").asDouble();

		return cart.getItems().stream()
				.filter(i -> i.getProduct_id().equals(targetId))
				.mapToDouble(i -> (i.getPrice() * i.getQuantity()) * (discountPercent / 100))
				.sum();
	}

	@Override
	public void apply(Cart cart, JsonNode details) {
		Long targetId = details.get("product_id").asLong();
		double discountPercent = details.get("discount").asDouble();

		for (CartItem item : cart.getItems()) {
			if (item.getProduct_id().equals(targetId)) {
				double discountValue = (item.getPrice() * item.getQuantity()) * (discountPercent / 100);
				item.setTotal_discount(discountValue);
			}
		}
	}
}