package com.api.coupon.domain.model;


import com.api.coupon.util.Util;

import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.Size;


@Embeddable
public class Code {
	
	@Size(min = 6, max = 6, message = "Code value should have at least 6 characters long")
	private String codeValue;
	
	public Code() {
		
	}
	
	public Code(String value) {
	        if (!value.matches("[A-Z0-9]+")) {
	           
	        }
	        this.codeValue = validateCouponCode(value);
	}

	public String getCodeValue() {
		return codeValue;
	}


	public void setCodeValue(String codeValue) {
		this.codeValue = validateCouponCode(codeValue);
	}
	
	
	public String validateCouponCode(String code) {
		
		StringBuilder estCode = new StringBuilder();
		
		for (int i = 0; i < code.length(); i++) {
			estCode.append((code.charAt(i)+"").matches(Util.validationRegex) ? 
					code.charAt(i) : "X");
		}
		
		return estCode.toString();
	}
	

}
