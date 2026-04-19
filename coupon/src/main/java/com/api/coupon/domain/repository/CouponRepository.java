package com.api.coupon.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.api.coupon.domain.model.Coupon;

@Repository
public interface CouponRepository extends JpaRepository<Coupon, Long>{

}
