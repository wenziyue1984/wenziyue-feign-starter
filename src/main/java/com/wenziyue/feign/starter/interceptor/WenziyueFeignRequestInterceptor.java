package com.wenziyue.feign.starter.interceptor;

import com.wenziyue.auth.core.constants.AuthConstants;
import com.wenziyue.auth.core.header.HeaderUtils;
import com.wenziyue.auth.core.model.LoginUser;
import com.wenziyue.auth.starter.helper.AuthHelper;
import com.wenziyue.framework.utils.TraceIdUtils;
import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.slf4j.MDC;
import org.springframework.util.StringUtils;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.util.Optional;

import static com.wenziyue.auth.core.constants.AuthConstants.TRACE_ID_HEADER;
import static com.wenziyue.feign.starter.constants.FeignConstants.FEIGN_HEADER;
import static com.wenziyue.feign.starter.constants.FeignConstants.FEIGN_HEADER_VALUE;
import static com.wenziyue.framework.trace.TraceIdConstants.TRACE_ID;

/**
 * @author wenziyue
 */
public class WenziyueFeignRequestInterceptor implements RequestInterceptor {

    @Override
    public void apply(RequestTemplate template) {

        // 1) 透传 traceId：优先用 MDC，没有就生成一个
        String traceId = Optional.ofNullable(MDC.get(TRACE_ID))
                .filter(StringUtils::hasText)
                .orElseGet(() -> {
                    String id = TraceIdUtils.getTraceId();
                    MDC.put(TRACE_ID, id);
                    return id;
                });
        template.header(TRACE_ID_HEADER, traceId);

        // 2) 透传 LoginUser：优先从 SecurityContext 拿
        LoginUser loginUser = AuthHelper.currentUser();
        if (loginUser != null && StringUtils.hasText(loginUser.getUserId())) {
            template.header(AuthConstants.USER_INFO_HEADER, HeaderUtils.serializeUserInfoToHeader(loginUser))
                    .header(AuthConstants.USER_ID_HEADER, loginUser.getUserId());
        } else {
            // 再退一步：如果还没进 SecurityContext，就从当前 HttpServletRequest 头里抄一份（暂时没必要）
//            if (RequestContextHolder.getRequestAttributes() instanceof ServletRequestAttributes) {
//                HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
//                template.header(AuthConstants.USER_INFO_HEADER, request.getHeader(AuthConstants.USER_INFO_HEADER))
//                        .header(AuthConstants.USER_ID_HEADER, request.getHeader(AuthConstants.USER_ID_HEADER));
//            }
        }

        // 3) 打内部调用标记
        template.header(FEIGN_HEADER, FEIGN_HEADER_VALUE);
    }

}
