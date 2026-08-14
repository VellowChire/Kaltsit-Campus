package com.alipay.sdk.p048m.p066i0;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.alipay.sdk.m.i0.c */
/* JADX INFO: loaded from: classes2.dex */
public class C3708c {

    /* JADX INFO: renamed from: a */
    public String f5037a;

    /* JADX INFO: renamed from: b */
    public Boolean f5038b;

    /* JADX INFO: renamed from: a */
    public void m2556a(boolean z) {
        this.f5038b = Boolean.valueOf(z);
    }

    /* JADX INFO: renamed from: a */
    public boolean m2557a() {
        return this.f5038b != null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m2558a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return TextUtils.equals(this.f5037a, str);
    }

    /* JADX INFO: renamed from: b */
    public void m2559b(String str) {
        this.f5037a = str;
    }

    /* JADX INFO: renamed from: b */
    public boolean m2560b() {
        Boolean bool = this.f5038b;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
