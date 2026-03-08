package com.monk.coupon.dto;

import java.util.List;


import lombok.Data;

@Data
public class UpdatedCart {
	private List<CartItem> items;
	private double total_price;
	private double total_discount;
	private double final_price;
}