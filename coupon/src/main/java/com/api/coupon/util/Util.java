package com.api.coupon.util;

public class Util {
	public static final String validationRegex = "^[a-zA-Z0-9]+$";
	public static final String jsonCoupon = "{" 
		    +"\"code\": {"
		    +"\"codeValue\": \"%$#ab\""
		    +"},"
		    +"\"description\" : \"Teste\","
		    +"\"discountValue\" : \"0.5\","
		    +"\"expirationDate\": \"2026-04-25T15:30:00\""
		    + "}";
}
