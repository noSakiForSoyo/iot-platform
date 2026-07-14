package com.nosakiforsoyo.iotplatform.model.interceptor;



import com.fasterxml.jackson.databind.ObjectMapper;
import com.nosakiforsoyo.iotplatform.model.context.UserContext;

import com.nosakiforsoyo.iotplatform.model.exception.JwtException;
import com.nosakiforsoyo.iotplatform.model.info.UserInfo;
import com.nosakiforsoyo.iotplatform.model.result.Result;
import com.nosakiforsoyo.iotplatform.model.util.jwtUtil;
import io.jsonwebtoken.ExpiredJwtException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import java.io.IOException;

@Slf4j
@Component
@RequiredArgsConstructor
public class JwtInterceptor implements HandlerInterceptor {

    private final jwtUtil jwtUtil;
    private final ObjectMapper objectMapper;


    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        request.setAttribute("StartTime",System.currentTimeMillis());
        String token = extractToken(request);
        if(token == null){
            return true;
        }
        try{
            Long userId = jwtUtil.getUserId(token);
            String Role = jwtUtil.getRole(token);
            UserInfo userInfo = new UserInfo();
            userInfo.setUserId(userId);
            userInfo.setRole(Role);
            UserContext.set(userInfo);
            request.setAttribute("UserId", userId);
            return true;
        }catch (ExpiredJwtException e){
            log.error("token已过期:{}", e.getMessage());
            writeError(response,401,"token已过期，请重新登录");
            return false;
        }catch (JwtException e){
            log.error("token错误:{}", e.getMessage());
            writeError(response,401,"无效的token");
            return false;
        }
    }



    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
        HandlerInterceptor.super.postHandle(request, response, handler, modelAndView);
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        HandlerInterceptor.super.afterCompletion(request, response, handler, ex);
        Long startTime = (Long) request.getAttribute("StartTime");
        if(startTime != null){
            Long cost =  System.currentTimeMillis() - startTime;
            Long userId = UserContext.getUserId();
            log.info("[REQUEST] {} {} | userId={} | status={} | cost={}ms",
                    request.getMethod(),
                    request.getRequestURI(),
                    userId != null ? userId : "anonymous",
                    response.getStatus(),
                    cost);
        }
        UserContext.remove();
    }
    public String extractToken(HttpServletRequest request){
        String authHeader = request.getHeader("Authorization");
        if(authHeader != null && authHeader.startsWith("Bearer ")){
            return authHeader.substring(7);
        }
        return null;
    }

    /**
     * 给response写入错误信息
     * @param response
     * @param code
     * @param message
     */
    private void writeError(HttpServletResponse response, int code, String message) throws IOException {
        response.setContentType("application/json;charset=UTF-8");
        response.setStatus(200);
        Result<Void> result = Result.error(code, message);
        String json = objectMapper.writeValueAsString(result);
        response.getWriter().write(json);
    }
}
