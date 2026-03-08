package com.monk.coupon.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class CouponNotFoundException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public CouponNotFoundException(Long id) {
		super("Coupon with ID " + id + " not found.");
	}
}