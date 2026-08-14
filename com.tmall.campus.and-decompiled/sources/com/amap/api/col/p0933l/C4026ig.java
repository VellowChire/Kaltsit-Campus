package com.amap.api.col.p0933l;

import android.content.Context;

/* JADX INFO: renamed from: com.amap.api.col.3l.ig */
/* JADX INFO: compiled from: OfflineLocEntity.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4026ig {

    /* JADX INFO: renamed from: a */
    public Context f7399a;

    /* JADX INFO: renamed from: b */
    public C3956fr f7400b;

    /* JADX INFO: renamed from: c */
    public String f7401c;

    public C4026ig(Context context, C3956fr c3956fr, String str) {
        this.f7399a = context.getApplicationContext();
        this.f7400b = c3956fr;
        this.f7401c = str;
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m5079a() {
        return C3957fs.m4537a(m5078a(this.f7399a, this.f7400b, this.f7401c));
    }

    /* JADX INFO: renamed from: a */
    public static String m5078a(Context context, C3956fr c3956fr, String str) {
        StringBuilder sb = new StringBuilder();
        try {
            sb.append("\"sdkversion\":\"");
            sb.append(c3956fr.m4508c());
            sb.append("\",\"product\":\"");
            sb.append(c3956fr.m4505a());
            sb.append("\",\"nt\":\"");
            sb.append(C3948fj.m4403d(context));
            sb.append("\",\"details\":");
            sb.append(str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return sb.toString();
    }
}
