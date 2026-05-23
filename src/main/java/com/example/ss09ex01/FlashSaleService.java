package com.example.ss09ex01;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FlashSaleService {
    private static final Logger logger = LoggerFactory.getLogger(FlashSaleService.class);

    public void applyDisconunt(String userId, String code){
        logger.info("Dang xu ly ma giam gia: {} cho user: {}", code, userId);

        try{
            logger.info("Ap dung ma giam gia thanh {} cong cho user {}",code, userId);
        }catch (Exception e){
            logger.error("Loi khi ap dung ma giam gia: {} cho user: {}. Loi: {}", code, userId, e.getMessage());
        }
    }
}
