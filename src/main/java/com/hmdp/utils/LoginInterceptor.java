package com.hmdp.utils;

import org.springframework.web.servlet.HandlerInterceptor;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;



/**
 * 登录拦截器
 */
public class LoginInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        //判断线程中是否有用户
        if (UserHolder.getUser() == null) {
            //未登录，拦截
            response.setStatus(401);
            return false;
        }
        // 用户已登录，放行
        return true;
    }

}
