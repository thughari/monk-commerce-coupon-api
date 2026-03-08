package com.monk.coupon.service;

import com.monk.coupon.dto.ApplicableCoupon;
import com.monk.coupon.dto.Cart;
import com.monk.coupon.dto.CartItem;
import com.monk.coupon.dto.UpdatedCart;
import com.monk.coupon.exception.CouponNotFoundException;
import com.monk.coupon.exception.CouponValidationException;
import com.monk.coupon.model.Coupon;
import com.monk.coupon.repository.CouponRepository;
import com.monk.coupon.strategy.CouponStrategyRegistry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class CouponService {

	@Autowired 
	private CouponRepository repository;
	@Autowired 
	private CouponStrategyRegistry registry;

	public Coupon create(Coupon c) { 
		return repository.save(c); 
	}

	public List<Coupon> getAll() { 
		return repository.findAll(); 
	}

	public Coupon getById(Long id) { 
		return repository.findById(id).orElseThrow(() -> new CouponNotFoundException(id)); 
	}

	public List<ApplicableCoupon> getApplicable(Cart cart) {
		List<ApplicableCoupon> results = new ArrayList<>();
		LocalDateTime now = LocalDateTime.now();
		for (Coupon c : repository.findAll()) {
			if (c.getExpirationDate() != null && c.getExpirationDate().isBefore(now)) {
				continue; 
			}
			var strategy = registry.getStrategy(c.getType());
			double discount = strategy.calculateDiscount(cart, c.getDetails());
			if (discount > 0) {
				results.add(new ApplicableCoupon(c.getId(), c.getType(), discount));
			}
		}
		return results;
	}

	public UpdatedCart apply(Long id, Cart cart) {
		Coupon c = getById(id);

		if (c.getExpirationDate() != null && c.getExpirationDate().isBefore(LocalDateTime.now())) {
			throw new CouponValidationException("Coupon has expired.");
		}

		var strategy = registry.getStrategy(c.getType());

		if (!strategy.isApplicable(cart, c.getDetails())) {
			throw new CouponValidationException("Coupon conditions not met for this cart.");
		}

		strategy.apply(cart, c.getDetails());

		double subtotal = cart.getItems().stream().mapToDouble(i -> i.getPrice() * i.getQuantity()).sum();
		double totalDiscount = cart.getItems().stream().mapToDouble(CartItem::getTotal_discount).sum();

		UpdatedCart res = new UpdatedCart();
		res.setItems(cart.getItems());
		res.setTotal_price(subtotal);
		res.setTotal_discount(totalDiscount);
		res.setFinal_price(subtotal - totalDiscount);
		return res;
	}

	public void delete(Long id) {
		repository.deleteById(id);
	}

	public Coupon update(Long id, Coupon c) {

		Coupon existing = repository.findById(id)
				.orElseThrow(() -> new RuntimeException("Coupon not found"));

		existing.setType(c.getType());
		existing.setDetails(c.getDetails());

		return repository.save(existing);
	}
}