package com.judecodes.redbook.controller;

import com.judecodes.redbook.RedBookApplication;
import com.judecodes.redbook.common.BaseResponse;
import com.judecodes.redbook.common.ResultUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/health")
public class HealthController {

    @GetMapping("test")
    public BaseResponse<String> health() {
        return ResultUtils.success("ok");
    }

}
