//package com.wenziyue.feign.starter.advice;
//
//import com.wenziyue.framework.common.ApiResult;
//import org.springframework.web.bind.annotation.ExceptionHandler;
//import org.springframework.web.bind.annotation.RestControllerAdvice;
//
///**
// * Feign 异常处理，在controller抛出异常时，会进入这里，但是framework starter已经有了全局异常处理，所以其实并不需要这个了
// *
// * @author wenziyue
// */
//@RestControllerAdvice
//public class FeignExceptionTranslator {
//
//    @ExceptionHandler(feign.FeignException.class)
//    public ApiResult<?> handleFeign(feign.FeignException e) {
//
//        // 其他情况按你现有“系统异常”风格
//        return ApiResult.error(String.valueOf(e.status()), "上游服务异常: " + e.getMessage());
//    }
//}
