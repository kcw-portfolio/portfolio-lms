package com.chonnam.clu.filters;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import com.chonnam.clu.program.enums.Auth;

/**
 *  로그인 세션 체크 필요 여부 판단을 위한 annotation.
 * 
 * default : Auth.NONE
 * 사용방법 conntroller 위에 
 * 로그인 세션 체크가 필요한 경우 : @IsAuth(isAuth = Auth.AUTH)
 * 로그인 세션 체크가 필요 없은 경우 : @IsAuth 
 * AuthInterceptor 에서 체크 하게됨
 */

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface IsAuth {
 
    Auth isAuth() default Auth.NONE;
 
}

