package com.anythink.china.p097a;

import android.content.Context;
import com.anythink.core.common.p202v.C5196j;
import com.anythink.core.p215e.C5263b;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.anythink.china.a.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4421b implements InterfaceC4423d {

    /* JADX INFO: renamed from: a */
    private static final String f10179a = "Y29tLmFlZ2lzLmd1YXJkLlRETkFIYW5kbGVy";

    /* JADX INFO: renamed from: b */
    private Object f10180b;

    /* JADX INFO: renamed from: c */
    private Method f10181c;

    public C4421b() {
        try {
            Class<?> cls = Class.forName(C5196j.m14472b(f10179a));
            Method method = cls.getMethod("getInstance", new Class[0]);
            method.setAccessible(true);
            this.f10180b = method.invoke(null, new Object[0]);
            Method method2 = cls.getMethod(C5263b.a.f18265A, Context.class, Long.TYPE);
            this.f10181c = method2;
            method2.setAccessible(true);
        } catch (Throwable unused) {
        }
    }

    @Override // com.anythink.china.p097a.InterfaceC4423d
    /* JADX INFO: renamed from: a */
    public final byte[] mo7178a(Context context, long j) {
        try {
            Object obj = this.f10180b;
            if (obj != null) {
                return (byte[]) this.f10181c.invoke(obj, context, Long.valueOf(j));
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
