package com.amap.api.col.p0933l;

import android.os.Build;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: renamed from: com.amap.api.col.3l.gq */
/* JADX INFO: compiled from: Rom.java */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC3982gq {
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
    private String f7088n;

    /* JADX INFO: renamed from: o */
    private int f7089o;

    /* JADX INFO: renamed from: p */
    private String f7090p;

    /* JADX INFO: renamed from: q */
    private String f7091q;

    /* JADX INFO: renamed from: r */
    private String f7092r = Build.MANUFACTURER;

    EnumC3982gq(String str) {
        this.f7088n = str;
    }

    /* JADX INFO: renamed from: a */
    public final String m4742a() {
        return this.f7088n;
    }

    /* JADX INFO: renamed from: a */
    public final void m4743a(int i) {
        this.f7089o = i;
    }

    /* JADX INFO: renamed from: b */
    public final String m4745b() {
        return this.f7090p;
    }

    /* JADX INFO: renamed from: a */
    public final void m4744a(String str) {
        this.f7090p = str;
    }

    /* JADX INFO: renamed from: b */
    public final void m4746b(String str) {
        this.f7091q = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "ROM{name='" + name() + DinamicTokenizer.TokenSQ + ",versionCode=" + this.f7089o + ", versionName='" + this.f7091q + DinamicTokenizer.TokenSQ + ",ma=" + this.f7088n + DinamicTokenizer.TokenSQ + ",manufacturer=" + this.f7092r + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
