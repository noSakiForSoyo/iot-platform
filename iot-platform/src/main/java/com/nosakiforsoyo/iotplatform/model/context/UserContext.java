package com.nosakiforsoyo.iotplatform.model.context;

import com.nosakiforsoyo.iotplatform.model.info.UserInfo;
import lombok.Data;

import java.util.Objects;

/**
 * 用于减少userinfo的频繁调用，并且便于传递上下文
 */
public class UserContext {

    private static final ThreadLocal<UserInfo> CONTEXT = new InheritableThreadLocal<>();

    public static UserInfo get(){
        return CONTEXT.get();
    }
    public static void set(UserInfo userInfo){
        CONTEXT.set(userInfo);
    }
    public static Long getUserId(){
        UserInfo info = CONTEXT.get();
        return info != null ? info.getUserId() : null;
    }
    public static String getRole(){
        UserInfo info = CONTEXT.get();
        return info != null ? info.getRole() : null;
    }
    public static Boolean isAdmin(){
        return "Admin".equals(getRole());
    }
    public static void remove(){
        CONTEXT.remove();
    }
}
