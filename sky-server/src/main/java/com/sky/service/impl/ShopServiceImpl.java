package com.sky.service.impl;

import com.sky.constant.ShopStatusConstant;
import com.sky.service.ShopService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
@Slf4j
@Service
public class ShopServiceImpl implements ShopService {
    @Autowired
    RedisTemplate redisTemplate;
    @Override
    public void setStatus(Integer status) {
        log.info("设置店铺的营业状态为：{}",status == 1 ? "营业中" : "打烊中");
        redisTemplate.opsForValue().set(ShopStatusConstant.KEY,status);

    }
}
