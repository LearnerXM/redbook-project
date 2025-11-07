package com.judecodes.redbook.utils;

import cn.hutool.crypto.digest.BCrypt;
import org.apache.commons.lang3.RandomStringUtils;

import java.util.Arrays;
import java.util.Collections;


public class PasswordEncoderUtil {
    // 加密（workFactor=12）
    public static String encryptPassword(String rawPassword) {
        return BCrypt.hashpw(rawPassword, BCrypt.gensalt(12));
    }

    // 校验
    public static boolean verifyPassword(String rawPassword, String encodedPassword) {
        return BCrypt.checkpw(rawPassword, encodedPassword);
    }

    public static String generateRandomDefaultPwd(){
        // 规则：2大写 + 2小写 + 2数字 + 2特殊字符（特殊字符选安全的，避免转义问题）
        String upper = RandomStringUtils.randomAlphabetic(2).toUpperCase();
        String lower = RandomStringUtils.randomAlphabetic(2).toLowerCase();
        String num = RandomStringUtils.randomNumeric(2);
        String special = RandomStringUtils.random(2, "!@#$%^&*()_+-="); // 筛选无冲突的特殊字符

        // 打乱字符顺序（避免固定格式）
        String rawPwd = upper + lower + num + special;
        char[] chars = rawPwd.toCharArray();
        Collections.shuffle(Arrays.asList(chars));
        return new String(chars);
    }
}