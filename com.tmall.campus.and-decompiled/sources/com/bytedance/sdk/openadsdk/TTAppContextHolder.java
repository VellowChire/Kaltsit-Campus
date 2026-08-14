package com.bytedance.sdk.openadsdk;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import com.byazt.p335du.C7565w;
import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 94, 95, 96, 1275})
public class TTAppContextHolder {

    /* JADX INFO: renamed from: vf */
    @SuppressLint({"StaticFieldLeak"})
    private static volatile Context f52026vf;

    public static Context getContext() {
        if (f52026vf == null) {
            setContext(null);
        }
        return f52026vf;
    }

    public static synchronized void setContext(Context context) {
        if (f52026vf == null) {
            if (context != null) {
                f52026vf = context.getApplicationContext();
            } else if (C11436vf.m55448vf() != null) {
                try {
                    Application applicationM55448vf = C11436vf.m55448vf();
                    f52026vf = applicationM55448vf;
                    if (applicationM55448vf != null) {
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.TTAppContextHolder$vf */
    @InterfaceC10114vf(m49241vf = {0, 94, 95, 96, 1602})
    public static class C11436vf {

        /* JADX INFO: renamed from: vf */
        @SuppressLint({"StaticFieldLeak"})
        private static volatile Application f52027vf;

        /* JADX INFO: renamed from: vf */
        public static Application m55448vf() {
            return f52027vf;
        }

        static {
            try {
                Object objM55447a = m55447a();
                f52027vf = (Application) objM55447a.getClass().getMethod("getApplication", new Class[0]).invoke(objM55447a, new Object[0]);
                C7565w.m32353dt("MyApplication", "application get success");
            } catch (Throwable th) {
                C7565w.m32356i("MyApplication", "application get failed", th);
            }
        }

        /* JADX INFO: renamed from: a */
        private static Object m55447a() {
            try {
                Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", new Class[0]);
                method.setAccessible(true);
                return method.invoke(null, new Object[0]);
            } catch (Throwable th) {
                C7565w.m32356i("MyApplication", "ActivityThread get error, maybe api level <= 4.2.2", th);
                return null;
            }
        }
    }
}
