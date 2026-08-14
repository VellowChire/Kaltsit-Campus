package com.vivo.push.util;

import android.content.Context;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.vivo.push.util.w */
/* JADX INFO: compiled from: SharePreferenceManager.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C24085w extends C24064b {

    /* JADX INFO: renamed from: b */
    private static C24085w f75843b;

    /* JADX INFO: renamed from: b */
    public static synchronized C24085w m83669b() {
        try {
            if (f75843b == null) {
                f75843b = new C24085w();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f75843b;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m83671a(Context context) {
        if (this.f75797a == null) {
            this.f75797a = context;
            m83592a(context, "com.vivo.push_preferences");
        }
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m83672c() {
        byte[] bArrM83670c = m83670c(m83597b("com.vivo.push.secure_cache_iv", ""));
        return (bArrM83670c == null || bArrM83670c.length <= 0) ? new byte[]{34, 32, 33, 37, 33, 34, 32, 33, 33, 33, 34, 41, 35, 32, 32, 32} : bArrM83670c;
    }

    /* JADX INFO: renamed from: d */
    public final byte[] m83673d() {
        byte[] bArrM83670c = m83670c(m83597b("com.vivo.push.secure_cache_key", ""));
        return (bArrM83670c == null || bArrM83670c.length <= 0) ? new byte[]{33, 34, 35, 36, 37, 38, 39, 40, 41, 32, 38, 37, 36, 35, 34, 33} : bArrM83670c;
    }

    /* JADX INFO: renamed from: c */
    private static byte[] m83670c(String str) {
        int length;
        byte[] bArr = null;
        try {
            String[] strArrSplit = str.split(SymbolExpUtil.SYMBOL_COMMA);
            if (strArrSplit.length > 0) {
                bArr = new byte[strArrSplit.length];
                length = strArrSplit.length;
            } else {
                length = 0;
            }
            for (int i = 0; i < length; i++) {
                bArr[i] = Byte.parseByte(strArrSplit[i].trim());
            }
        } catch (Exception e) {
            C24077o.m83632a("SharePreferenceManager", "getCodeBytes error:" + e.getMessage());
        }
        return bArr;
    }
}
