package com.octopus.p1218ad.utils;

import android.content.Context;
import android.text.TextUtils;
import com.octopus.p1217a.C17072a;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: loaded from: classes6.dex */
public class OctUtil implements InvocationHandler {

    /* JADX INFO: renamed from: a */
    private static OctUtil f64312a;

    /* JADX INFO: renamed from: com.octopus.ad.utils.OctUtil$C */
    public interface InterfaceC17340C {
        /* JADX INFO: renamed from: e */
        String mo75030e(String str);
    }

    /* JADX INFO: renamed from: com.octopus.ad.utils.OctUtil$E */
    public interface InterfaceC17341E {
        /* JADX INFO: renamed from: e */
        void mo75608e(Throwable th);
    }

    private native Object nativeEntry(int i, Object[] objArr);

    @Override // java.lang.reflect.InvocationHandler
    public native Object invoke(Object obj, Method method, Object[] objArr);

    private OctUtil() {
    }

    /* JADX INFO: renamed from: a */
    public static OctUtil m75641a() {
        if (f64312a == null) {
            f64312a = new OctUtil();
        }
        return f64312a;
    }

    /* JADX INFO: renamed from: a */
    public void m75643a(Context context) {
        callVoid(1, context);
    }

    /* JADX INFO: renamed from: b */
    public String m75648b() {
        return callString(2, new Object[0]);
    }

    /* JADX INFO: renamed from: c */
    public String m75650c() {
        return callString(3, new Object[0]);
    }

    /* JADX INFO: renamed from: d */
    public int m75651d() {
        return callInt(5, new Object[0]);
    }

    /* JADX INFO: renamed from: e */
    public void m75652e() {
        callVoid(6, new Object[0]);
    }

    /* JADX INFO: renamed from: a */
    public String m75642a(Context context, int i) {
        return callString(4, context, Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: a */
    public void m75647a(String str) {
        callVoid(7, str);
    }

    /* JADX INFO: renamed from: a */
    public void m75645a(InterfaceC17340C interfaceC17340C, int i) {
        callVoid(8, interfaceC17340C, Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: a */
    public void m75646a(InterfaceC17341E interfaceC17341E) {
        callVoid(9, interfaceC17341E);
    }

    private static void crashCallback(String str) {
        C17177f.m74453d("OctopusAd", "crashCallback: " + str);
        C17072a.m73404a().m73413b();
    }

    /* JADX INFO: renamed from: a */
    public void m75644a(Context context, String str, String str2, boolean z, InterfaceC17340C interfaceC17340C) {
        callVoid(10, context, str, str2, Boolean.valueOf(z), interfaceC17340C);
    }

    /* JADX INFO: renamed from: b */
    public void m75649b(Context context, String str, String str2, boolean z, InterfaceC17340C interfaceC17340C) {
        if (context == null || TextUtils.isEmpty(str)) {
            if (interfaceC17340C != null) {
                interfaceC17340C.mo75030e(BiddingConst.ADN_ID.OTHER);
                return;
            }
            return;
        }
        try {
            m75644a(context, str, str2, z, interfaceC17340C);
        } catch (Throwable th) {
            C17177f.m74450a("OctopusAd", "A Throwable Caught", th);
            if (interfaceC17340C != null) {
                interfaceC17340C.mo75030e("-2," + th);
            }
        }
    }

    private Object callRaw(int i, Object... objArr) {
        C17343a.m75676b();
        try {
            return nativeEntry(i, objArr);
        } catch (UnsatisfiedLinkError e) {
            C17177f.m74450a("OctopusAd", "nativeEntry not implemented, cmd=" + i, e);
            return null;
        } catch (Throwable th) {
            C17177f.m74450a("OctopusAd", "nativeEntry failed, cmd=" + i, th);
            return null;
        } finally {
            C17343a.m75690c();
        }
    }

    private void callVoid(int i, Object... objArr) {
        callRaw(i, objArr);
    }

    private String callString(int i, Object... objArr) {
        Object objCallRaw = callRaw(i, objArr);
        return objCallRaw == null ? "" : String.valueOf(objCallRaw);
    }

    private int callInt(int i, Object... objArr) {
        Object objCallRaw = callRaw(i, objArr);
        if (objCallRaw instanceof Number) {
            return ((Number) objCallRaw).intValue();
        }
        if (!(objCallRaw instanceof String)) {
            return 0;
        }
        try {
            return Integer.parseInt((String) objCallRaw);
        } catch (Throwable unused) {
            return 0;
        }
    }

    static {
        try {
            C17343a.m75668a();
        } catch (Throwable th) {
            C17177f.m74450a("OctopusAd", "A Throwable Caught", th);
        }
    }
}
