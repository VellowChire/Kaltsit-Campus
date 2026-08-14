package com.varbto.utils.crash;

import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class CrashReport {

    /* JADX INFO: renamed from: a */
    public final String f75568a;

    /* JADX INFO: renamed from: b */
    public final EnumC23966a f75569b;

    /* JADX INFO: renamed from: c */
    public final int f75570c;

    /* JADX INFO: renamed from: d */
    public final String f75571d;

    /* JADX INFO: renamed from: e */
    public final String f75572e;

    /* JADX INFO: renamed from: f */
    public final Map f75573f;

    public CrashReport(String str, EnumC23966a enumC23966a, int i, String str2, String str3, Map<String, String> map) {
        this.f75568a = str;
        this.f75569b = enumC23966a;
        this.f75570c = i;
        this.f75571d = str2;
        this.f75572e = str3;
        this.f75573f = map;
    }

    public EnumC23966a getCategory() {
        return this.f75569b;
    }

    public int getConfidence() {
        return this.f75570c;
    }

    public String getErrorId() {
        return this.f75568a;
    }

    public String getMatchedPackage() {
        return this.f75571d;
    }

    public String getMatchedType() {
        return this.f75572e;
    }

    public Map<String, String> getMetadata() {
        return this.f75573f;
    }
}
