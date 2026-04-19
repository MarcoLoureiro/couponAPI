package com.api.coupon.domain.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.api.coupon.domain.model.Code;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;

public class CouponDTO {
	
	
	@NotNull(message = "code required")
	@Schema(example = "DISCO6")
	private Code code;
	
	@NotNull(message = "description required")
	@Schema(example = "A 6% discount coupon")
	private String description;
	
	
	@NotNull(message = "discount required")
	@DecimalMin(value = "0.5", message = "Discount value should be greater than or equal to 0.5")
	@Schema(example = "0.5")
	private BigDecimal discountValue;
	
	@NotNull(message = "expiration date required")
	@FutureOrPresent(message = "expirationDate should be greater or equals to actual date")
	@Schema(example = "2026-04-25T15:30:00")
	private LocalDate expirationDate;
	

	public Code getCode() {
		return code;
	}

	public void setCode(Code code) {
		this.code = code;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public BigDecimal getDiscountValue() {
		return discountValue;
	}

	public void setDiscountValue(BigDecimal discountValue) {
		this.discountValue = discountValue;
	}

	public LocalDate getExpirationDate() {
		return expirationDate;
	}

	public void setExpirationDate(LocalDate expirationDate) {
		this.expirationDate = expirationDate;
	}
	
}
