package com.byazt.p581pe;

import com.p1574uc.crashsdk.export.LogType;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: renamed from: com.byazt.pe.t */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC9451t {
    LAUNCH("launch"),
    JAVA(LogType.JAVA_TYPE),
    NATIVE("native"),
    ANR(LogType.ANR_TYPE),
    BLOCK(AtomString.ATOM_EXT_block),
    ENSURE("ensure"),
    DART("dart"),
    CUSTOM_JAVA("custom_java"),
    ALL("all");


    /* JADX INFO: renamed from: fo */
    public String f42141fo;

    EnumC9451t(String str) {
        this.f42141fo = str;
    }

    /* JADX INFO: renamed from: vf */
    public String m45116vf() {
        return this.f42141fo;
    }
}
