package com.monk.coupon.dto;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ApplicableCoupon {
	private Long coupon_id;
	private String type;
	private double discount;
}
