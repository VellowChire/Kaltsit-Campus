package com.anythink.core.common.p114a;

import android.text.TextUtils;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.anythink.core.common.a.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C4527g {

    /* JADX INFO: renamed from: a */
    private String f11040a;

    /* JADX INFO: renamed from: b */
    private String f11041b;

    /* JADX INFO: renamed from: c */
    private String f11042c;

    /* JADX INFO: renamed from: d */
    private int f11043d;

    /* JADX INFO: renamed from: e */
    private String f11044e;

    /* JADX INFO: renamed from: a */
    public final String m7858a() {
        if (TextUtils.isEmpty(this.f11040a)) {
            return "";
        }
        return this.f11040a;
    }

    /* JADX INFO: renamed from: a */
    public final void m7860a(String str) {
        this.f11040a = str;
    }

    /* JADX INFO: renamed from: b */
    public final String m7861b() {
        if (TextUtils.isEmpty(this.f11041b)) {
            return "";
        }
        return this.f11041b;
    }

    /* JADX INFO: renamed from: b */
    public final void m7862b(String str) {
        this.f11041b = str;
    }

    /* JADX INFO: renamed from: c */
    public final String m7863c() {
        if (TextUtils.isEmpty(this.f11042c)) {
            return "";
        }
        return this.f11042c;
    }

    /* JADX INFO: renamed from: c */
    public final void m7864c(String str) {
        this.f11042c = str;
    }

    /* JADX INFO: renamed from: d */
    public final int m7865d() {
        return this.f11043d;
    }

    /* JADX INFO: renamed from: a */
    public final void m7859a(int i) {
        this.f11043d = i;
    }

    /* JADX INFO: renamed from: e */
    public final String m7867e() {
        if (TextUtils.isEmpty(this.f11044e)) {
            return "";
        }
        return this.f11044e;
    }

    /* JADX INFO: renamed from: d */
    public final void m7866d(String str) {
        this.f11044e = str;
    }

    public final String toString() {
        return "AdxOfferTrackingRecordBean{placementId='" + this.f11040a + DinamicTokenizer.TokenSQ + ", dspId='" + this.f11041b + DinamicTokenizer.TokenSQ + ", offerId='" + this.f11042c + DinamicTokenizer.TokenSQ + ", tkType=" + this.f11043d + ", extraInfo='" + this.f11044e + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
