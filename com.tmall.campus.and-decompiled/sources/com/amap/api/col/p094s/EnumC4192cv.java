package com.amap.api.col.p094s;

import android.os.Build;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: renamed from: com.amap.api.col.s.cv */
/* JADX INFO: compiled from: Rom.java */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC4192cv {
    MIUI("xiaomi"),
    Flyme(AgooConstants.MESSAGE_SYSTEM_SOURCE_MEIZU),
    EMUI(AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI),
    ColorOS("oppo"),
    FuntouchOS("vivo"),
    SmartisanOS("smartisan"),
    AmigoOS("amigo"),
    EUI("letv"),
    Sense("htc"),
    LG("lge"),
    Google("google"),
    NubiaUI("nubia"),
    Other("");


    /* JADX INFO: renamed from: n */
    private String f8661n;

    /* JADX INFO: renamed from: o */
    private int f8662o;

    /* JADX INFO: renamed from: p */
    private String f8663p;

    /* JADX INFO: renamed from: q */
    private String f8664q;

    /* JADX INFO: renamed from: r */
    private String f8665r = Build.MANUFACTURER;

    EnumC4192cv(String str) {
        this.f8661n = str;
    }

    /* JADX INFO: renamed from: a */
    public final String m6274a() {
        return this.f8661n;
    }

    /* JADX INFO: renamed from: a */
    public final void m6275a(int i) {
        this.f8662o = i;
    }

    /* JADX INFO: renamed from: b */
    public final String m6277b() {
        return this.f8663p;
    }

    /* JADX INFO: renamed from: a */
    public final void m6276a(String str) {
        this.f8663p = str;
    }

    /* JADX INFO: renamed from: b */
    public final void m6278b(String str) {
        this.f8664q = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "ROM{name='" + name() + DinamicTokenizer.TokenSQ + ",versionCode=" + this.f8662o + ", versionName='" + this.f8664q + DinamicTokenizer.TokenSQ + ",ma=" + this.f8661n + DinamicTokenizer.TokenSQ + ",manufacturer=" + this.f8665r + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
