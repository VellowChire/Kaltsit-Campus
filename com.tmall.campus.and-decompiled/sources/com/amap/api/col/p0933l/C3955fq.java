package com.amap.api.col.p0933l;

import android.content.Context;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.URI;
import java.util.List;

/* JADX INFO: renamed from: com.amap.api.col.3l.fq */
/* JADX INFO: compiled from: ProxyUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3955fq {
    /* JADX INFO: renamed from: a */
    public static Proxy m4500a(Context context) {
        try {
            return m4501a(context, new URI("http://restsdk.amap.com"));
        } catch (Throwable th) {
            C3987gv.m4789b(th, "pu", "gp");
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Proxy m4501a(Context context, URI uri) {
        Proxy proxy;
        if (m4502c(context)) {
            try {
                List<Proxy> listSelect = ProxySelector.getDefault().select(uri);
                if (listSelect == null || listSelect.isEmpty() || (proxy = listSelect.get(0)) == null) {
                    return null;
                }
                if (proxy.type() == Proxy.Type.DIRECT) {
                    return null;
                }
                return proxy;
            } catch (Throwable th) {
                C3987gv.m4789b(th, "pu", "gpsc");
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m4502c(Context context) {
        return C3948fj.m4422n(context) == 0;
    }
}
