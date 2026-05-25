package com.attraction.session09_bai01.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class FlashSaleService {

    public void applyDiscount(String userId, String code) {

        log.info("Dang xu ly ma: {} cho user: {}", code, userId);

        try {

            // ... logic

            log.info("Ap dung ma giam gia thanh cong");

        } catch (Exception e) {

            log.error("Ap dung ma giam gia that bai cho user: {}, code: {}", userId, code, e);

        }

    }
}