package com.byazt.kow;

import android.util.SparseArray;
import com.byazt.p505ln.C8826qa;
import com.byazt.p562oh.C9289dt;
import com.byazt.p575oy.C9420y;
import com.byazt.p657sn.InterfaceSharedPreferencesC9951i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11133n;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.kow.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1068, 63})
public class C8665a {

    /* JADX INFO: renamed from: vf */
    public static InterfaceSharedPreferencesC9951i f38330vf;

    /* JADX INFO: renamed from: a */
    private static void m40099a() {
        if (f38330vf == null) {
            f38330vf = C11133n.m54445vf("csj_live");
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m40104vf(String str) {
        m40099a();
        try {
            InterfaceSharedPreferencesC9951i interfaceSharedPreferencesC9951i = f38330vf;
            if (interfaceSharedPreferencesC9951i != null) {
                f38330vf.put("live_init_".concat(String.valueOf(str)), interfaceSharedPreferencesC9951i.get("live_init_".concat(String.valueOf(str)), 0) + 1);
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m40100a(String str) {
        m40099a();
        try {
            InterfaceSharedPreferencesC9951i interfaceSharedPreferencesC9951i = f38330vf;
            if (interfaceSharedPreferencesC9951i != null) {
                interfaceSharedPreferencesC9951i.put("live_init_".concat(String.valueOf(str)), 0);
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: t */
    public static boolean m40102t(String str) {
        m40099a();
        InterfaceSharedPreferencesC9951i interfaceSharedPreferencesC9951i = f38330vf;
        return interfaceSharedPreferencesC9951i == null || interfaceSharedPreferencesC9951i.get("live_init_".concat(String.valueOf(str)), 0) < 5;
    }

    /* JADX INFO: renamed from: dt */
    public static void m40101dt(String str) {
        m40103vf();
        m40100a(str);
    }

    /* JADX INFO: renamed from: vf */
    public static void m40103vf() {
        try {
            Function<SparseArray<Object>, Object> functionM44958w = C9420y.m44864qa().m44958w(4);
            if (functionM44958w != null) {
                functionM44958w.apply(C9289dt.m43885vf().m43888vf(100).m43890vf(Void.class).m43889vf(0, "com.byted.live.lite").m43887a());
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }
}
