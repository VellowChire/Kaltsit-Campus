package com.vivo.push.cache;

import android.content.Context;
import com.vivo.push.util.C24077o;
import com.vivo.push.util.C24088z;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.vivo.push.cache.b */
/* JADX INFO: compiled from: ConfigManagerFactory.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C24039b {

    /* JADX INFO: renamed from: a */
    private static volatile C24039b f75711a;

    /* JADX INFO: renamed from: b */
    private InterfaceC24041d f75712b;

    private C24039b() {
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C24039b m83483a() {
        try {
            if (f75711a == null) {
                f75711a = new C24039b();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f75711a;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC24041d m83484a(Context context) {
        String str;
        InterfaceC24041d interfaceC24041d = this.f75712b;
        if (interfaceC24041d != null) {
            return interfaceC24041d;
        }
        try {
            if (C24088z.m83683a(context)) {
                str = "com.vivo.push.cache.ServerConfigManagerImpl";
            } else {
                str = "com.vivo.push.cache.ClientConfigManagerImpl";
            }
            Method method = Class.forName(str).getMethod("getInstance", Context.class);
            C24077o.m83645d("ConfigManagerFactory", "createConfig success is ".concat(str));
            InterfaceC24041d interfaceC24041d2 = (InterfaceC24041d) method.invoke(null, context);
            this.f75712b = interfaceC24041d2;
            return interfaceC24041d2;
        } catch (Exception e) {
            e.printStackTrace();
            C24077o.m83640b("ConfigManagerFactory", "createConfig error", e);
            return null;
        }
    }
}
