package com.api.coupon.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.api.coupon.domain.exception.BusinessException;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.FutureOrPresent;

@Entity
public class Coupon {

	public Coupon() {
	}
	

	public Coupon(Code code, String description, @DecimalMin("0.5") BigDecimal discountValue,
			@FutureOrPresent LocalDate expirationDate) {
		this.code = code;
		this.description = description;
		this.discountValue = discountValue;
		this.expirationDate = expirationDate;
	}

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Valid
	@Column(nullable = false)
	private Code code;
	
	@Column(nullable =  false)
	private String description;
	
	@Column(nullable = false)
	private BigDecimal discountValue;
	
	@Column(nullable = false)
	private LocalDate expirationDate;
	
	@Column(nullable = true)
	private Boolean isDeleted = false;
	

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
		
	public void deleteCoupon() {
		if(isDeleted != null && isDeleted) {
			throw new BusinessException("409","Coupon already deleted");
		}else {
			isDeleted = true;
		}
	}

	public Boolean getIsDeleted() {
		return isDeleted;
	}
	
}

