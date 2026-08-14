package com.taobao.android.sns4android.util;

import android.text.TextUtils;
import com.ali.user.mobile.login.LoginFrom;
import com.ali.user.mobile.model.LoginType;
import com.ali.user.mobile.model.TokenType;

/* JADX INFO: loaded from: classes6.dex */
public class UTConstans {

    public static class Args {
        public static final String UT_RESULT = "result";
    }

    public static class CustomEvent {
        public static final String UT_SNS_AUTHCODE_CANCEL = "snsAuthCode_cancel";
        public static final String UT_SNS_AUTHCODE_COMMIT = "snsAuthCode_commit";
        public static final String UT_SNS_AUTHCODE_FAILURE = "snsAuthCode_failure";
        public static final String UT_SNS_AUTHCODE_SUCCESS = "snsAuthCode_success";
        public static final String UT_SNS_LOGIN_RESULT = "SNS_LoginResult";
    }

    public static class PageName {
        public static final String UT_PAGE_EXTENT_ALIPAY3 = "Page_Extent_Alipay";
        public static final String UT_PAGE_EXTENT_DINGTALK = "Page_Extent_DINGTALK";
        public static final String UT_PAGE_EXTENT_HONOR = "Page_Extent_Honor";
        public static final String UT_PAGE_EXTENT_LINE = "Page_Extent_Line";
        public static final String UT_PAGE_EXTENT_QQ = "Page_Extent_QQ";
        public static final String UT_PAGE_EXTENT_TAOBAO3 = "Page_Extent_Taobao";
        public static final String UT_PAGE_EXTENT_UC = "Page_Extent_UC";
        public static final String UT_PAGE_EXTENT_WEIBO = "Page_Extent_Weibo";
        public static final String UT_PAGE_EXTENT_WEIXIN = "Page_Extent_Weixin";
    }

    public static String convertSnsTypeToLoginType(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String str2 = str.toLowerCase() + TokenType.LOGIN;
        if (TextUtils.equals("weixin", str)) {
            return LoginType.LocalLoginType.LOGIN_TYPE_WEIXIN;
        }
        if (TextUtils.equals("qq", str)) {
            return LoginType.LocalLoginType.LOGIN_TYPE_QQ;
        }
        return TextUtils.equals("wangyi_mail", str) ? LoginType.LocalLoginType.LOGIN_TYPE_NETEASE : str2;
    }

    public static void setLoginFrom(String str) {
        if (LoginType.ServerLoginType.LoginTypeQQ.getType().equals(str)) {
            LoginFrom.setCurrentLoginFrom("3");
            return;
        }
        if (LoginType.ServerLoginType.LoginTypeWeibo.getType().equals(str)) {
            LoginFrom.setCurrentLoginFrom("2");
            return;
        }
        if (LoginType.ServerLoginType.LoginTypeWeixin.getType().equals(str)) {
            LoginFrom.setCurrentLoginFrom("1");
        } else if ("alipay".equals(str)) {
            LoginFrom.setCurrentLoginFrom("7");
        } else if (LoginType.ServerLoginType.TaobaoSSOLogin.getType().equals(str)) {
            LoginFrom.setCurrentLoginFrom("6");
        }
    }

    public static String convertSnsPlatformToLoginType(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String str2 = str.toLowerCase() + TokenType.LOGIN;
        if (TextUtils.equals("weixin", str)) {
            return LoginType.LocalLoginType.LOGIN_TYPE_WEIXIN;
        }
        if (TextUtils.equals("qq", str)) {
            return LoginType.LocalLoginType.LOGIN_TYPE_QQ;
        }
        return TextUtils.equals("alipay3", str) ? LoginType.LocalLoginType.LOGIN_TYPE_ALIPAY : str2;
    }
}
