package com.ali.user.mobile.utils;

/* JADX INFO: loaded from: classes.dex */
public class Constants {
    public static final String AUTH_TYPE = "authType";
    public static final String FROM_REGIST_KEY = "from_register";
    public static final String RESET_LOGIN_STATUS = "NOTIFY_LOGIN_STATUS_RESET";

    public enum AuthType {
        BIND_AUTH("bindAuth");

        private String authType;

        public String getAuthType() {
            return this.authType;
        }

        AuthType(String str) {
            this.authType = str;
        }
    }
}
