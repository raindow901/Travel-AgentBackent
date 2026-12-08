package com.test.result;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum ResponseEnum {
    LOGIN_USER_NULL(301,"用户不存在，请注册喵"),
    LOGIN_PASSWORD_ERROR(302,"密码错误喵"),
    LOGIN_CAPTCHA_ERROR(303,"验证码错误喵"),
    REGISTER_ERROR(304,"注册失败"),
    REGISTER_EXISE_ERROR(305,"账号已存在请更改账号名");
    private Integer code;
    private String msg;
}
