package com.smartdigimkt.p1442y4;

import android.content.Context;
import java.lang.reflect.Method;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.smartdigimkt.y4.g */
/* JADX INFO: loaded from: classes6.dex */
public final class CallableC19243g implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f70923a;

    public CallableC19243g(Context context) {
        this.f70923a = context;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        try {
            try {
                Class<?> cls = Class.forName("com.google.android.gms.ads.identifier.AdvertisingIdClient");
                Class<?> cls2 = Class.forName("com.google.android.gms.ads.identifier.AdvertisingIdClient$Info");
                Object objInvoke = cls.getMethod("getAdvertisingIdInfo", Context.class).invoke(null, this.f70923a);
                Method method = cls2.getMethod("getId", null);
                method.setAccessible(true);
                return (String) method.invoke(objInvoke, null);
            } catch (Throwable unused) {
                return AbstractC19238c.m78245a(this.f70923a).f70914a;
            }
        } catch (Throwable unused2) {
            String str = AbstractC19244h.f70950a;
            return "";
        }
    }
}
