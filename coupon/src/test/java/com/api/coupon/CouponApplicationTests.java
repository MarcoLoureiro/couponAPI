package com.api.coupon;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;

import com.api.coupon.domain.dto.CouponDTO;
import com.api.coupon.domain.exception.BusinessException;
import com.api.coupon.domain.model.Code;
import com.api.coupon.domain.model.Coupon;
import com.api.coupon.domain.repository.CouponRepository;
import com.api.coupon.service.CouponService;

@ExtendWith(MockitoExtension.class)
@SpringBootTest
class CouponApplicationTests {

	@InjectMocks
	private CouponService couponService;

	@Mock
	private CouponRepository couponRepository;

	@Test
	void contextLoads() {
	}

	@Test
	void testDeleteCoupon() {
		Coupon coupon = new Coupon();

		coupon.deleteCoupon();

		assertTrue(coupon.getIsDeleted());
	}

	@Test
	void testDeleteCouponAlreadyDeleted() {
		Coupon coupon = new Coupon();

		coupon.deleteCoupon();

		BusinessException ex = assertThrows(BusinessException.class, coupon::deleteCoupon);

		assertEquals("Coupon already deleted", ex.getMessage());
	}

	@Test
	void testDeleteCouponByIdSuccess() {

		Coupon coupon = new Coupon();

		when(couponRepository.findById(1L)).thenReturn(Optional.of(coupon));

		couponService.deleteCoupon(1L);

		assertTrue(coupon.getIsDeleted());
		verify(couponRepository).save(coupon);
	}

	@Test
	void testDeleteCouponByIdNotFound() {

		when(couponRepository.findById(1L)).thenReturn(Optional.empty());

		BusinessException ex = assertThrows(BusinessException.class, () -> couponService.deleteCoupon(1L));

		assertEquals("Coupon not found", ex.getMessage());
	}

	@Test
	void testInsertCouponSuccess() {

		CouponDTO dto = new CouponDTO();
		Code code = new Code();
		code.setCodeValue("DISCO6");

		dto.setCode(code);
		dto.setDescription("Coupon");
		dto.setDiscountValue(BigDecimal.valueOf(0.5));
		dto.setExpirationDate(LocalDate.now().plusDays(5));

		when(couponRepository.saveAndFlush(any(Coupon.class))).thenAnswer(invocation -> invocation.getArgument(0));

		couponService.insertCoupon(dto);

		verify(couponRepository).saveAndFlush(any(Coupon.class));
	}

}
