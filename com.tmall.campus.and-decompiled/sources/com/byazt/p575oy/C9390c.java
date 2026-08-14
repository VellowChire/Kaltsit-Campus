package com.byazt.p575oy;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.util.SparseArray;
import com.byazt.p468js.C8573vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p763xd.C10674z;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.oy.c */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 37, 527})
public class C9390c {

    /* JADX INFO: renamed from: a */
    public static volatile C10674z f41619a;

    /* JADX INFO: renamed from: dt */
    public static volatile Context f41620dt;

    /* JADX INFO: renamed from: t */
    public static final AtomicBoolean f41621t = new AtomicBoolean(false);

    /* JADX INFO: renamed from: vf */
    public static volatile InterfaceC9408p<C8573vf> f41622vf;

    public static Context getContext() {
        if (f41620dt == null) {
            f41620dt = vf.m44362vf();
        }
        return f41620dt;
    }

    /* JADX INFO: renamed from: vf */
    public static synchronized void m44360vf(Context context) {
        if (f41620dt == null && context != null) {
            f41620dt = context.getApplicationContext();
        }
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC9408p<C8573vf> m44358vf() {
        if (f41622vf == null) {
            synchronized (C9390c.class) {
                try {
                    if (f41622vf == null) {
                        f41622vf = new C9394e(getContext());
                    }
                } finally {
                }
            }
        }
        return f41622vf;
    }

    /* JADX INFO: renamed from: a */
    public static C10674z m44357a() {
        if (f41619a == null) {
            synchronized (C10674z.class) {
                try {
                    if (f41619a == null) {
                        f41619a = new C10674z();
                    }
                } finally {
                }
            }
        }
        return f41619a;
    }

    /* JADX INFO: renamed from: vf */
    public static Function<SparseArray<Object>, Object> m44359vf(int i) {
        return C9406n.m44688vf().m44693vf(i);
    }

    /* JADX INFO: renamed from: com.byazt.oy.c$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 37, 506})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        @SuppressLint({"StaticFieldLeak"})
        public static volatile Application f41623vf;

        /* JADX INFO: renamed from: vf */
        public static Application m44362vf() {
            return f41623vf;
        }

        static {
            try {
                Object objM44361a = m44361a();
                f41623vf = (Application) objM44361a.getClass().getMethod("getApplication", new Class[0]).invoke(objM44361a, new Object[0]);
                C8826qa.m41121a("MyApplication", "application get success");
            } catch (Throwable th) {
                C8826qa.m41122a("MyApplication", "application get failed", th);
            }
        }

        /* JADX INFO: renamed from: a */
        private static Object m44361a() {
            try {
                Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", new Class[0]);
                method.setAccessible(true);
                return method.invoke(null, new Object[0]);
            } catch (Throwable th) {
                C8826qa.m41122a("MyApplication", "ActivityThread get error, maybe api level <= 4.2.2", th);
                return null;
            }
        }
    }
}
