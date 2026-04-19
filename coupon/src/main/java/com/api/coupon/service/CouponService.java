package com.api.coupon.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.api.coupon.domain.dto.CouponDTO;
import com.api.coupon.domain.exception.BusinessException;
import com.api.coupon.domain.model.Coupon;
import com.api.coupon.domain.repository.CouponRepository;

@Service
public class CouponService {
	
	@Autowired
	private CouponRepository couponRepository;
	
	public Coupon insertCoupon(CouponDTO coupon) {
		
		Coupon newCoupon = converterDtoToEntity(coupon);
		
		return this.couponRepository.saveAndFlush(newCoupon);
	}
	
	public Coupon deleteCoupon(Long id) {
		Optional<Coupon> coupon = couponRepository.findById(id);
		
		if(coupon.isPresent()) {
			coupon.get().deleteCoupon();
			couponRepository.save(coupon.get());
			return coupon.get();
		}

		throw new BusinessException("404","Coupon not found");
	}

	
	private Coupon converterDtoToEntity(CouponDTO couponDTO) {
		return new Coupon(couponDTO.getCode(),couponDTO.getDescription(), couponDTO.getDiscountValue(), couponDTO.getExpirationDate());
	}
}
