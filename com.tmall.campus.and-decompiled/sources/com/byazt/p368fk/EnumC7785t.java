package com.byazt.p368fk;

/* JADX INFO: renamed from: com.byazt.fk.t */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC7785t {
    JSON(".json"),
    ZIP(".zip");


    /* JADX INFO: renamed from: t */
    public final String f33265t;

    EnumC7785t(String str) {
        this.f33265t = str;
    }

    /* JADX INFO: renamed from: vf */
    public String m34300vf() {
        return ".temp" + this.f33265t;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f33265t;
    }
}
