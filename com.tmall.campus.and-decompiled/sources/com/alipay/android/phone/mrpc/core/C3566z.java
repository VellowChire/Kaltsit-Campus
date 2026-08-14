package com.alipay.android.phone.mrpc.core;

import android.os.Looper;
import com.alipay.android.phone.mrpc.core.p038a.C3535d;
import com.alipay.android.phone.mrpc.core.p038a.C3536e;
import com.alipay.mobile.framework.service.annotation.OperationType;
import com.alipay.mobile.framework.service.annotation.ResetCookie;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.alipay.android.phone.mrpc.core.z */
/* JADX INFO: loaded from: classes2.dex */
public final class C3566z {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal<Object> f4778a = new ThreadLocal<>();

    /* JADX INFO: renamed from: b */
    public static final ThreadLocal<Map<String, Object>> f4779b = new ThreadLocal<>();

    /* JADX INFO: renamed from: c */
    public byte f4780c = 0;

    /* JADX INFO: renamed from: d */
    public AtomicInteger f4781d = new AtomicInteger();

    /* JADX INFO: renamed from: e */
    public C3564x f4782e;

    public C3566z(C3564x c3564x) {
        this.f4782e = c3564x;
    }

    /* JADX INFO: renamed from: a */
    public final Object m2221a(Method method, Object[] objArr) {
        if (Looper.myLooper() != null && Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalThreadStateException("can't in main thread call rpc .");
        }
        OperationType operationType = (OperationType) method.getAnnotation(OperationType.class);
        boolean z = method.getAnnotation(ResetCookie.class) != null;
        Type genericReturnType = method.getGenericReturnType();
        method.getAnnotations();
        ThreadLocal<Object> threadLocal = f4778a;
        threadLocal.set(null);
        ThreadLocal<Map<String, Object>> threadLocal2 = f4779b;
        threadLocal2.set(null);
        if (operationType == null) {
            throw new IllegalStateException("OperationType must be set.");
        }
        String strValue = operationType.value();
        int iIncrementAndGet = this.f4781d.incrementAndGet();
        try {
            if (this.f4780c == 0) {
                C3536e c3536e = new C3536e(iIncrementAndGet, strValue, objArr);
                if (threadLocal2.get() != null) {
                    c3536e.mo2144a(threadLocal2.get());
                }
                byte[] bArr = (byte[]) new C3550j(this.f4782e.m2219a(), method, iIncrementAndGet, strValue, c3536e.mo2145a(), z).mo2170a();
                threadLocal2.set(null);
                Object objMo2143a = new C3535d(genericReturnType, bArr).mo2143a();
                if (genericReturnType != Void.TYPE) {
                    threadLocal.set(objMo2143a);
                }
            }
            return threadLocal.get();
        } catch (RpcException e) {
            e.setOperationType(strValue);
            throw e;
        }
    }
}
