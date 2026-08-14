package com.mobile.auth;

import mtopsdk.ssrcore.util.SsrErrorConstant;
import p007cj.mobile.p015wm.common.utils.ErrorInfo;

/* JADX INFO: loaded from: classes5.dex */
public class O00o {
    private int O000000o;
    private String O00000Oo;

    private O00o(int i, String str) {
        this.O000000o = i;
        this.O00000Oo = str;
    }

    public static O00o O000000o(int i) {
        switch (i) {
            case 102102:
                return new O00o(102102, "网络异常");
            case 102223:
                return new O00o(102223, "数据解析异常");
            case 102508:
                return new O00o(102508, "数据网络切换失败");
            case ErrorInfo.Code.WM_200025 /* 200025 */:
                return new O00o(ErrorInfo.Code.WM_200025, SsrErrorConstant.MSG_SSRE_LOGIN_TIMEOUT);
            case 200039:
                return new O00o(200039, "电信取号接口失败");
            case 200050:
                return new O00o(200050, "EOF异常");
            default:
                return new O00o(i, "网络异常");
        }
    }

    public int O000000o() {
        return this.O000000o;
    }

    public String O00000Oo() {
        return this.O00000Oo;
    }
}
