package com.vivo.push.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* JADX INFO: renamed from: com.vivo.push.util.q */
/* JADX INFO: compiled from: NetUtils.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C24079q {
    /* JADX INFO: renamed from: a */
    public static NetworkInfo m83650a(Context context) {
        try {
            return ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Exception e) {
            C24077o.m83634a("NetUtils", e);
            return null;
        }
    }
}
