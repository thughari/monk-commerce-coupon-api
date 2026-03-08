package com.monk.coupon.service;

import com.monk.coupon.exception.CouponValidationException;
import com.monk.coupon.model.Coupon;
import com.monk.coupon.repository.CouponRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.time.LocalDateTime;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CouponServiceTest {

	@Mock
	private CouponRepository repository;

	@InjectMocks
	private CouponService couponService;

	@Test
	void testApply_ExpiredCoupon_ThrowsException() {
		Coupon expiredCoupon = new Coupon();
		expiredCoupon.setId(1L);
		expiredCoupon.setExpirationDate(LocalDateTime.now().minusDays(1));

		when(repository.findById(1L)).thenReturn(Optional.of(expiredCoupon));

		assertThrows(CouponValidationException.class, () -> {
			couponService.apply(1L, null);
		});
	}
}