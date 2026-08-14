package com.amap.api.services.core;

import android.content.Context;
import com.amap.api.col.p094s.C4136at;
import com.amap.api.col.p094s.C4163bt;
import com.amap.api.col.p094s.C4167bx;
import com.amap.api.col.p094s.C4171ca;
import com.amap.api.col.p094s.C4248i;
import com.amap.api.col.p094s.C4249j;

/* JADX INFO: loaded from: classes2.dex */
public class ServiceSettings {
    public static final String CHINESE = "zh-CN";
    public static final String ENGLISH = "en";
    public static final int HTTP = 1;
    public static final int HTTPS = 2;

    /* JADX INFO: renamed from: c */
    private static ServiceSettings f9488c;

    /* JADX INFO: renamed from: a */
    private String f9489a = "zh-CN";

    /* JADX INFO: renamed from: b */
    private int f9490b = 1;

    /* JADX INFO: renamed from: d */
    private int f9491d = 20000;

    /* JADX INFO: renamed from: e */
    private int f9492e = 20000;

    public int getConnectionTimeOut() {
        return this.f9491d;
    }

    public int getSoTimeOut() {
        return this.f9492e;
    }

    public void setConnectionTimeOut(int i) {
        if (i < 5000) {
            this.f9491d = 5000;
        } else if (i > 30000) {
            this.f9491d = 30000;
        } else {
            this.f9491d = i;
        }
    }

    public void setSoTimeOut(int i) {
        if (i < 5000) {
            this.f9492e = 5000;
        } else if (i > 30000) {
            this.f9492e = 30000;
        } else {
            this.f9492e = i;
        }
    }

    private ServiceSettings() {
    }

    public static ServiceSettings getInstance() {
        if (f9488c == null) {
            f9488c = new ServiceSettings();
        }
        return f9488c;
    }

    public void setLanguage(String str) {
        this.f9489a = str;
    }

    public void setProtocol(int i) {
        this.f9490b = i;
        C4167bx.m6077a().m6084a(this.f9490b == 2);
    }

    public String getLanguage() {
        return this.f9489a;
    }

    public int getProtocol() {
        return this.f9490b;
    }

    public void setApiKey(String str) {
        C4163bt.m5990a(str);
    }

    public void destroyInnerAsynThreadPool() {
        try {
            C4136at.m5799b();
        } catch (Throwable th) {
            C4249j.m6618a(th, "ServiceSettings", "destroyInnerAsynThreadPool");
        }
    }

    public static synchronized void updatePrivacyShow(Context context, boolean z, boolean z2) {
        C4171ca.m6108a(context, z, z2, C4248i.m6603a(false));
    }

    public static synchronized void updatePrivacyAgree(Context context, boolean z) {
        C4171ca.m6107a(context, z, C4248i.m6603a(false));
    }
}
