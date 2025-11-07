package com.judecodes.redbook.configuration;

import com.google.common.util.concurrent.RateLimiter;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

public class SmsLimiter {
    // 存储每个手机号的限流器（1分钟1次 = 1/60 QPS）
    private static final ConcurrentHashMap<String, RateLimiter> PHONE_LIMITERS = new ConcurrentHashMap<>();

    // 获取手机号的限流器（懒加载）
    private static RateLimiter getPhoneLimiter(String phone) {
        return PHONE_LIMITERS.computeIfAbsent(phone, k -> RateLimiter.create(1.0 / 60)); // 1/60 QPS
    }

    // 检查是否允许发送
    public static boolean canSend(String phone) {
        RateLimiter limiter = getPhoneLimiter(phone);
        return limiter.tryAcquire(1, 0, TimeUnit.MILLISECONDS); // 尝试获取1个令牌，无等待
    }
}
