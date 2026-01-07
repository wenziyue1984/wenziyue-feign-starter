package com.wenziyue.feign.starter.advice;

import com.wenziyue.framework.common.ApiResult;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * @author wenziyue
 */
@RestControllerAdvice
public class FeignExceptionTranslator {

    @ExceptionHandler(feign.FeignException.class)
    public ApiResult<?> handleFeign(feign.FeignException e) {

        // 其他情况按你现有“系统异常”风格
        return ApiResult.error(String.valueOf(e.status()), "上游服务异常: " + e.getMessage());
    }
}
