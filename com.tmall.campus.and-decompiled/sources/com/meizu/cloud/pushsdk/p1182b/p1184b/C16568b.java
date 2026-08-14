package com.meizu.cloud.pushsdk.p1182b.p1184b;

import com.meizu.cloud.pushinternal.DebugLogger;
import java.lang.reflect.Constructor;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.b.b.b */
/* JADX INFO: loaded from: classes5.dex */
public class C16568b {

    /* JADX INFO: renamed from: a */
    public final C16567a f61559a;

    /* JADX INFO: renamed from: b */
    public final Class<?>[] f61560b;

    public C16568b(C16567a c16567a, Class<?>... clsArr) {
        this.f61559a = c16567a;
        this.f61560b = clsArr;
    }

    /* JADX INFO: renamed from: a */
    public <T> C16570d<T> m72414a(Object... objArr) {
        C16570d<T> c16570d = new C16570d<>();
        try {
            Constructor<?> declaredConstructor = this.f61559a.m72413a().getDeclaredConstructor(this.f61560b);
            declaredConstructor.setAccessible(true);
            c16570d.f61566b = (T) declaredConstructor.newInstance(objArr);
            c16570d.f61565a = true;
        } catch (Exception e) {
            DebugLogger.m72306e("ReflectConstructor", "newInstance", e);
        }
        return c16570d;
    }
}
