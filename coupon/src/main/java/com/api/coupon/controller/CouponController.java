package com.api.coupon.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import jakarta.validation.Valid;

import com.api.coupon.domain.dto.CouponDTO;
import com.api.coupon.domain.model.Coupon;
import com.api.coupon.service.CouponService;
import com.api.coupon.util.Util;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;

@RestController
@RequestMapping("/api")
public class CouponController {
	
	@Autowired
	private CouponService couponService;
	

	
    @Operation(summary = "Create coupon")
    @ApiResponse(responseCode = "201", description = "Coupon created")
	@PostMapping("/coupon")
	public ResponseEntity<CouponDTO> createCoupon(@Parameter(description = "Coupon fields", example = Util.jsonCoupon) @Valid @RequestBody CouponDTO coupon){
		
		couponService.insertCoupon(coupon);
		return new ResponseEntity<CouponDTO>(coupon,HttpStatus.CREATED);
	}
	
    @Operation(summary = "Delete coupon")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Coupon deleted", content = @Content()),
        @ApiResponse(responseCode = "404", description = "Coupon not found", content = @Content()),
        @ApiResponse(responseCode = "409", description = "Coupon is already deleted", content = @Content())
    })
	
	@DeleteMapping("/coupon/{id}")
	public ResponseEntity<Coupon> deleteCouponById(@Parameter(description = "Coupon id", example = "1") @PathVariable Long id){
		
		couponService.deleteCoupon(id);
		
		return ResponseEntity.noContent().build();
	}

}
