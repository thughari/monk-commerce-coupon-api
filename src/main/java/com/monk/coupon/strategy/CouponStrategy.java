package com.monk.coupon.strategy;

import com.fasterxml.jackson.databind.JsonNode;
import com.monk.coupon.dto.Cart;

public interface CouponStrategy {

	boolean isApplicable(Cart cart, JsonNode details);

	double calculateDiscount(Cart cart, JsonNode details);

	void apply(Cart cart, JsonNode details);

	String getType();

}