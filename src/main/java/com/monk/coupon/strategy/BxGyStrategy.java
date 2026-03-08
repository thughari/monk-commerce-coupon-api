package com.monk.coupon.strategy;

import com.fasterxml.jackson.databind.JsonNode;
import com.monk.coupon.dto.Cart;
import com.monk.coupon.dto.CartItem;

import java.util.HashSet;
import java.util.Set;

import org.springframework.stereotype.Service;

@Service
public class BxGyStrategy implements CouponStrategy {
	
	@Override
	public String getType() { 
		return "bxgy"; 
	}

	@Override
	public boolean isApplicable(Cart cart, JsonNode details) {
		return calculateDiscount(cart, details) > 0;
	}

	@Override
	public double calculateDiscount(Cart cart, JsonNode details) {
		int buyReq = 0;
		Set<Long> buyPids = new HashSet<>();
		for (JsonNode bp : details.get("buy_products")) {
			buyPids.add(bp.get("product_id").asLong());
			buyReq += bp.get("quantity").asInt();
		}

		int cartBuyCount = cart.getItems().stream()
				.filter(i -> buyPids.contains(i.getProduct_id()))
				.mapToInt(CartItem::getQuantity).sum();

		int times = Math.min(cartBuyCount / buyReq, details.get("repition_limit").asInt());
		if (times <= 0) return 0;

		double discount = 0;
		for (JsonNode gp : details.get("get_products")) {
			Long getPid = gp.get("product_id").asLong();
			int freeQty = gp.get("quantity").asInt() * times;
			double price = cart.getItems().stream()
					.filter(i -> i.getProduct_id().equals(getPid))
					.mapToDouble(CartItem::getPrice).findFirst().orElse(25.0);
			discount += price * freeQty;
		}
		return discount;
	}

	@Override
	public void apply(Cart cart, JsonNode details) {
		int buyReq = 0;
		Set<Long> buyPids = new HashSet<>();
		for (JsonNode bp : details.get("buy_products")) {
			buyPids.add(bp.get("product_id").asLong());
			buyReq += bp.get("quantity").asInt();
		}

		int cartBuyCount = cart.getItems().stream().filter(i -> buyPids.contains(i.getProduct_id())).mapToInt(CartItem::getQuantity).sum();
		int times = Math.min(cartBuyCount / buyReq, details.get("repition_limit").asInt());

		for (JsonNode gp : details.get("get_products")) {
			Long getPid = gp.get("product_id").asLong();
			int totalFreeQty = gp.get("quantity").asInt() * times;

			CartItem target = cart.getItems().stream().filter(i -> i.getProduct_id().equals(getPid)).findFirst().orElse(null);
			if (target != null) {
				target.setQuantity(target.getQuantity() + totalFreeQty);
				target.setTotal_discount(totalFreeQty * target.getPrice());
			} else {
				cart.getItems().add(new CartItem(getPid, totalFreeQty, 25.0, totalFreeQty * 25.0));
			}
		}
	}
}