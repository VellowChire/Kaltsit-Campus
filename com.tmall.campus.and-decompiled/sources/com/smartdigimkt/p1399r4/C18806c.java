package com.smartdigimkt.p1399r4;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.common.p117d.C4570t;
import com.smartdigimkt.p1418u4.C19041a;
import com.smartdigimkt.p1418u4.C19045e;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.smartdigimkt.r4.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C18806c {

    /* JADX INFO: renamed from: b */
    public static volatile C18806c f68815b;

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap f68816a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public static C18806c m77581a() {
        if (f68815b == null) {
            synchronized (C18806c.class) {
                try {
                    if (f68815b == null) {
                        f68815b = new C18806c();
                    }
                } finally {
                }
            }
        }
        return f68815b;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC18804a m77582a(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            if (context instanceof Activity) {
                context = context.getApplicationContext();
            }
            InterfaceC18804a interfaceC18804a = (InterfaceC18804a) this.f68816a.get(str);
            if (interfaceC18804a != null) {
                return interfaceC18804a;
            }
            C19045e c19045e = new C19045e(new C18807d(context, str, (TextUtils.isEmpty(str) || !str.equalsIgnoreCase(C4570t.b.f11861g)) ? 1 : 0, 1));
            this.f68816a.put(str, c19045e);
            return c19045e;
        }
        return new C19041a();
    }
}
