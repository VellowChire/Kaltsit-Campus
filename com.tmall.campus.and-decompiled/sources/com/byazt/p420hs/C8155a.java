package com.byazt.p420hs;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import com.byazt.lzt.C8877a;
import com.byazt.lzt.InterfaceC8878vf;
import com.byazt.p483kk.C8651a;
import com.byazt.p515mb.C8895t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p791yk.C10922vf;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.byazt.hs.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 900, 63})
public class C8155a {

    /* JADX INFO: renamed from: a */
    public static volatile C8895t f35503a;

    /* JADX INFO: renamed from: t */
    public static volatile InterfaceC8878vf<C10922vf> f35504t;

    /* JADX INFO: renamed from: vf */
    @SuppressLint({"StaticFieldLeak"})
    public static volatile Context f35505vf;

    public static Context getContext() {
        if (f35505vf == null) {
            m36857vf(null);
        }
        return f35505vf;
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC8878vf<C10922vf> m36856vf() {
        if (f35504t == null) {
            synchronized (C8155a.class) {
                try {
                    if (f35504t == null) {
                        f35504t = new C8877a();
                    }
                } finally {
                }
            }
        }
        return f35504t;
    }

    /* JADX INFO: renamed from: vf */
    public static synchronized void m36857vf(Context context) {
        if (f35505vf == null) {
            synchronized (C8155a.class) {
                if (vf.m36859vf() != null) {
                    try {
                        Application applicationM36859vf = vf.m36859vf();
                        f35505vf = applicationM36859vf;
                        if (applicationM36859vf != null) {
                            return;
                        }
                    } catch (Throwable unused) {
                    }
                }
                if (context != null) {
                    f35505vf = context.getApplicationContext();
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C8895t m36855a() {
        if (f35503a == null) {
            synchronized (C8895t.class) {
                try {
                    if (f35503a == null) {
                        f35503a = new C8895t();
                    }
                } finally {
                }
            }
        }
        return f35503a;
    }

    /* JADX INFO: renamed from: com.byazt.hs.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 900, 108})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        @SuppressLint({"StaticFieldLeak"})
        public static volatile Application f35506vf;

        /* JADX INFO: renamed from: vf */
        public static Application m36859vf() {
            return f35506vf;
        }

        static {
            try {
                Object objM36858a = m36858a();
                f35506vf = (Application) objM36858a.getClass().getMethod("getApplication", new Class[0]).invoke(objM36858a, new Object[0]);
                C8651a.m40003dt("MyApplication", "application get success");
            } catch (Throwable th) {
                C8651a.m40001a("MyApplication", "application get failed", th);
            }
        }

        /* JADX INFO: renamed from: a */
        private static Object m36858a() {
            try {
                Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", new Class[0]);
                method.setAccessible(true);
                return method.invoke(null, new Object[0]);
            } catch (Throwable th) {
                C8651a.m40001a("MyApplication", "ActivityThread get error, maybe api level <= 4.2.2", th);
                return null;
            }
        }
    }
}
