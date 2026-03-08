package com.monk.coupon.controller;


import com.monk.coupon.dto.ApplicableCoupon;
import com.monk.coupon.dto.CartRequest;
import com.monk.coupon.dto.UpdatedCart;
import com.monk.coupon.model.Coupon;
import com.monk.coupon.service.CouponService;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class CouponController {
	
	@Autowired 
	private CouponService service;

	@PostMapping("/coupons")
	public Coupon create(@RequestBody Coupon c) { 
		return service.create(c); 
	}

	@GetMapping("/coupons")
	public List<Coupon> getAll() { 
		return service.getAll(); 
	}

	@GetMapping("/coupons/{id}")
	public Coupon getById(@PathVariable Long id) { 
		return service.getById(id); 
	}

	@PutMapping("/coupons/{id}")
	public Coupon update(@PathVariable Long id, @RequestBody Coupon c) { 
		return service.update(id, c); 
	}

	@DeleteMapping("/coupons/{id}")
	public void delete(@PathVariable Long id) {
		service.delete(id); 
	}

	@PostMapping("/applicable-coupons")
	public Map<String, List<ApplicableCoupon>> applicable(@RequestBody CartRequest req) {
		return Map.of("applicable_coupons", service.getApplicable(req.getCart()));
	}

	@PostMapping("/apply-coupon/{id}")
	public Map<String, UpdatedCart> apply(@PathVariable Long id, @RequestBody CartRequest req) {
		return Map.of("updated_cart", service.apply(id, req.getCart()));
	}
}