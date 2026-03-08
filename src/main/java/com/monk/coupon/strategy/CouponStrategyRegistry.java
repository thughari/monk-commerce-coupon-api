package com.monk.coupon.strategy;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class CouponStrategyRegistry {

	private final Map<String, CouponStrategy> strategies;

	public CouponStrategyRegistry(List<CouponStrategy> strategyList) {
		strategies = strategyList.stream()
				.collect(Collectors.toMap(CouponStrategy::getType, Function.identity()));
	}

	public CouponStrategy getStrategy(String type) {
		CouponStrategy strategy = strategies.get(type);
		if (strategy == null) throw new IllegalArgumentException("Unsupported coupon type: " + type);
		return strategy;
	}
}