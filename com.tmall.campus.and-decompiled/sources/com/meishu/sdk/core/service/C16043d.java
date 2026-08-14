package com.meishu.sdk.core.service;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.meishu.sdk.core.service.d */
/* JADX INFO: compiled from: MsLifecycleUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16043d {

    /* JADX INFO: renamed from: a */
    public static final Handler f60025a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b */
    public static WeakReference<Activity> f60026b = null;

    /* JADX INFO: renamed from: c */
    public static Runnable f60027c = null;

    /* JADX INFO: renamed from: d */
    public static AtomicInteger f60028d = new AtomicInteger(0);

    /* JADX INFO: renamed from: e */
    public static boolean f60029e = false;

    /* JADX INFO: renamed from: f */
    public static final List<InterfaceC16044e> f60030f = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: a */
    public static boolean m71787a() {
        return f60028d.get() > 0;
    }

    /* JADX INFO: renamed from: a */
    public static void m71785a(InterfaceC16044e interfaceC16044e) {
        if (interfaceC16044e == null) {
            return;
        }
        try {
            List<InterfaceC16044e> list = f60030f;
            if (list.contains(interfaceC16044e)) {
                return;
            }
            list.add(interfaceC16044e);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m71788b(InterfaceC16044e interfaceC16044e) {
        if (interfaceC16044e == null) {
            return;
        }
        try {
            f60030f.remove(interfaceC16044e);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71786a(boolean z) {
        try {
            List<InterfaceC16044e> list = f60030f;
            if (list.isEmpty()) {
                return;
            }
            ArrayList arrayList = null;
            for (InterfaceC16044e interfaceC16044e : new ArrayList(list)) {
                try {
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                if (!interfaceC16044e.onAppStateUpdate(z)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(interfaceC16044e);
                }
            }
            if (arrayList != null) {
                f60030f.removeAll(arrayList);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
