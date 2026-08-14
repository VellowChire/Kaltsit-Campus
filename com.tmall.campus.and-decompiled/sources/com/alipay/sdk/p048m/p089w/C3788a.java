package com.alipay.sdk.p048m.p089w;

import android.content.Context;
import android.os.SystemClock;
import android.util.Pair;
import com.alipay.sdk.p048m.p069k.C3718a;
import com.alipay.sdk.p048m.p069k.C3719b;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.alipay.sdk.p048m.p087u.C3777e;
import com.alipay.sdk.p048m.p087u.C3786n;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.alipay.sdk.m.w.a */
/* JADX INFO: loaded from: classes2.dex */
public class C3788a {

    /* JADX INFO: renamed from: a */
    public static final String f5636a = "CDT";

    /* JADX INFO: renamed from: b */
    public static final int f5637b = 1;

    /* JADX INFO: renamed from: c */
    public static final int f5638c = 2;

    /* JADX INFO: renamed from: d */
    public static final int f5639d = 3;

    /* JADX INFO: renamed from: e */
    public static final int f5640e = 4;

    /* JADX INFO: renamed from: f */
    public static final int f5641f = 5;

    /* JADX INFO: renamed from: g */
    public static ConcurrentHashMap<Integer, Pair<Long, ?>> f5642g;

    /* JADX INFO: renamed from: h */
    public static ExecutorService f5643h = Executors.newFixedThreadPool(16);

    /* JADX INFO: renamed from: com.alipay.sdk.m.w.a$a */
    public interface a<T, R> {
        /* JADX INFO: renamed from: a */
        R mo3061a(T t);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m3060a(int i, Object obj) {
        try {
            if (f5642g == null) {
                f5642g = new ConcurrentHashMap<>();
            }
            f5642g.put(Integer.valueOf(i), new Pair<>(Long.valueOf(SystemClock.elapsedRealtime()), obj));
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Pair<Boolean, ?> m3057a(int i, TimeUnit timeUnit, long j) {
        ConcurrentHashMap<Integer, Pair<Long, ?>> concurrentHashMap = f5642g;
        if (concurrentHashMap == null) {
            return new Pair<>(Boolean.FALSE, null);
        }
        Pair<Long, ?> pair = concurrentHashMap.get(Integer.valueOf(i));
        if (pair == null) {
            return new Pair<>(Boolean.FALSE, null);
        }
        Long l = (Long) pair.first;
        Object obj = pair.second;
        if (l != null && SystemClock.elapsedRealtime() - l.longValue() <= TimeUnit.MILLISECONDS.convert(j, timeUnit)) {
            return new Pair<>(Boolean.TRUE, obj);
        }
        return new Pair<>(Boolean.FALSE, null);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m3059a() {
        f5642g = null;
    }

    /* JADX INFO: renamed from: a */
    public static Context m3056a(Context context) {
        if (context == null) {
            return null;
        }
        return context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public static <T> T m3058a(int i, long j, TimeUnit timeUnit, a<Object, Boolean> aVar, Callable<T> callable, boolean z, long j2, TimeUnit timeUnit2, C3770a c3770a, boolean z2) {
        T tCall;
        try {
            Pair<Boolean, ?> pairM3057a = m3057a(i, timeUnit, j);
            if (((Boolean) pairM3057a.first).booleanValue() && aVar.mo3061a(pairM3057a.second).booleanValue()) {
                C3777e.m2959d("getC", i + " got " + pairM3057a.second);
                return (T) pairM3057a.second;
            }
            if (z2 && C3786n.m3051h()) {
                C3718a.m2606b(c3770a, C3719b.f5131l, "ch_get_main", "" + i);
                C3777e.m2959d("getC", i + " skip");
                tCall = null;
            } else {
                if (z) {
                    tCall = f5643h.submit(callable).get(j2, timeUnit2);
                } else {
                    tCall = callable.call();
                }
                m3060a(i, tCall);
            }
            C3777e.m2959d("getC", i + " new " + tCall);
            return tCall;
        } catch (Throwable th) {
            C3777e.m2954a(f5636a, "ch_get_e|" + i, th);
            C3718a.m2602a(c3770a, C3719b.f5131l, "ch_get_e|" + i, th);
            C3777e.m2959d("getC", i + " err");
            return null;
        }
    }
}
