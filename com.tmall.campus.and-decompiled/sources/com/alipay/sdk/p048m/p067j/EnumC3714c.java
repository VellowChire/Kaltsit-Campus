package com.alipay.sdk.p048m.p067j;

import com.google.android.exoplayer2.PlaybackException;

/* JADX INFO: renamed from: com.alipay.sdk.m.j.c */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC3714c {
    SUCCEEDED(9000, "处理成功"),
    FAILED(4000, "系统繁忙，请稍后再试"),
    CANCELED(6001, "用户取消"),
    NETWORK_ERROR(6002, "网络连接异常"),
    ACTIVITY_NOT_START_EXIT(PlaybackException.ERROR_CODE_DRM_DEVICE_REVOKED, "支付未完成"),
    PARAMS_ERROR(4001, "参数错误"),
    DOUBLE_REQUEST(5000, "重复请求"),
    PAY_WAITTING(8000, "支付结果确认中");


    /* JADX INFO: renamed from: a */
    public int f5065a;

    /* JADX INFO: renamed from: b */
    public String f5066b;

    EnumC3714c(int i, String str) {
        this.f5065a = i;
        this.f5066b = str;
    }

    /* JADX INFO: renamed from: a */
    public void m2585a(int i) {
        this.f5065a = i;
    }

    /* JADX INFO: renamed from: b */
    public int m2587b() {
        return this.f5065a;
    }

    /* JADX INFO: renamed from: b */
    public static EnumC3714c m2583b(int i) {
        return i != 4001 ? i != 5000 ? i != 8000 ? i != 9000 ? i != 6001 ? i != 6002 ? FAILED : NETWORK_ERROR : CANCELED : SUCCEEDED : PAY_WAITTING : DOUBLE_REQUEST : PARAMS_ERROR;
    }

    /* JADX INFO: renamed from: a */
    public void m2586a(String str) {
        this.f5066b = str;
    }

    /* JADX INFO: renamed from: a */
    public String m2584a() {
        return this.f5066b;
    }
}
