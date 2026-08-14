package com.ali.user.mobile.model;

import android.text.TextUtils;
import com.taobao.android.weex_framework.common.MUSConstants;

/* JADX INFO: loaded from: classes.dex */
public class LoginType {

    public static class LocalLoginType {
        public static final String ALIPAY_TRUST_LOGIN = "alipayTrustLogin";
        public static final String ASO_LOGIN = "asoLogin";
        public static final String AUTO_LOGIN = "autologin";
        public static final String BIO_LOGIN = "bioLogin";
        public static final String LOGIN2REGISTER_LOGIN = "login2Register";
        public static final String LOGIN_TYPE_ALIPAY = "alipayLogin";
        public static final String LOGIN_TYPE_NETEASE = "neteaseLogin";
        public static final String LOGIN_TYPE_QQ = "tencentLogin";
        public static final String LOGIN_TYPE_WEIXIN = "wechatLogin";
        public static final String MOBILE_REGISTER_LOGIN = "mobileRegister";
        public static final String MOBILE_VERIFY_LOGIN = "mobileVerifyLogin";
        public static final String NICK_SMS_LOGIN = "nickSmsLogin";
        public static final String ONE_KEY_REGISTER_LOGIN = "oneKeyRegister";
        public static final String PWD_LOGIN = "pwdLogin";
        public static final String RETRIVE_PWD_LOGIN = "retrivePwd";
        public static final String SCAN_FACE_LOGIN = "scanfaceLogin";
        public static final String SIM_LOGIN = "simLogin";
        public static final String SMS_LOGIN = "smsLogin";
        public static final String SSO_LOGIN = "tbssoLogin";
        public static final String SSO_SILENT = "ssoSilent";
    }

    public enum ServerLoginType {
        BIOLOGIN(LocalLoginType.BIO_LOGIN),
        SMSLogin(LocalLoginType.SMS_LOGIN),
        SimLogin(LocalLoginType.SIM_LOGIN),
        MobileVerifyLogin(LocalLoginType.MOBILE_VERIFY_LOGIN),
        AutoLogin("autoLogin"),
        TokenLogin("tokenlogin"),
        UnifySsoLogin("unifysso"),
        QrLogin("qrLogin"),
        TaobaoSSOLogin("taobao"),
        AlipaySSOLogin("alipayAso"),
        FaceLogin(TokenType.FACE_LOGIN),
        LoginTypeQQ("qq"),
        LoginTypeWeixin("weixin"),
        LoginTypeWeibo("weibo"),
        LoginTypeRegister("register"),
        CheckSession("checksession"),
        MergeAccount(TokenType.MERGE_ACCOUNT),
        TouristLogin("touristLogin"),
        PasswordLogin(MUSConstants.PASSWORD),
        DingTalk("dingtalk"),
        HonorLogin("honor"),
        FingerPrint("fingerprintLogin");

        private String type;

        ServerLoginType(String str) {
            this.type = str;
        }

        public String getType() {
            return this.type;
        }
    }

    public static String convert(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (LocalLoginType.PWD_LOGIN.equals(str)) {
            return ServerLoginType.PasswordLogin.getType();
        }
        if (LocalLoginType.AUTO_LOGIN.equals(str)) {
            return ServerLoginType.AutoLogin.getType();
        }
        if (LocalLoginType.ASO_LOGIN.equals(str) || LocalLoginType.ALIPAY_TRUST_LOGIN.equals(str) || LocalLoginType.LOGIN_TYPE_ALIPAY.equals(str)) {
            return ServerLoginType.AlipaySSOLogin.getType();
        }
        if (LocalLoginType.SSO_LOGIN.equals(str)) {
            return ServerLoginType.TaobaoSSOLogin.getType();
        }
        if (LocalLoginType.SCAN_FACE_LOGIN.equals(str)) {
            return ServerLoginType.FaceLogin.getType();
        }
        if (LocalLoginType.LOGIN2REGISTER_LOGIN.equals(str) || "oneKeyRegister".equals(str)) {
            return ServerLoginType.LoginTypeRegister.getType();
        }
        if (LocalLoginType.LOGIN_TYPE_WEIXIN.equals(str)) {
            return ServerLoginType.LoginTypeWeixin.getType();
        }
        return LocalLoginType.LOGIN_TYPE_QQ.equals(str) ? ServerLoginType.LoginTypeQQ.getType() : str;
    }
}
