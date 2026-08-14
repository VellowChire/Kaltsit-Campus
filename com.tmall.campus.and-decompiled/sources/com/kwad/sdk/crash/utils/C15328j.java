package com.kwad.sdk.crash.utils;

import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.kwad.sdk.crash.utils.j */
/* JADX INFO: loaded from: classes5.dex */
public final class C15328j {
    /* JADX INFO: renamed from: aU */
    public static String m69889aU(long j) {
        String strValueOf;
        String strValueOf2;
        long j2 = j / 60000;
        long j3 = (j - (60000 * j2)) / 1000;
        if (j2 < 10) {
            strValueOf = "0" + j2;
        } else {
            strValueOf = String.valueOf(j2);
        }
        if (j3 < 10) {
            strValueOf2 = "0" + j3;
        } else {
            strValueOf2 = String.valueOf(j3);
        }
        return strValueOf + SymbolExpUtil.SYMBOL_COLON + strValueOf2;
    }
}
