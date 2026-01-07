package com.wenziyue.feign.starter.config;

import feign.RequestInterceptor;
import org.springframework.context.annotation.Bean;
import com.wenziyue.feign.starter.interceptor.WenziyueFeignRequestInterceptor;

/**
 * @author wenziyue
 */

public class WenziyueFeignAutoConfiguration {

    @Bean
    public RequestInterceptor wenziyueFeignRequestInterceptor() {
        return new WenziyueFeignRequestInterceptor();
    }
}
