package com.byazt.xml;

import android.os.Build;
import com.byakv.p249y.FlippedV2Impl;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.pza.C9542a;
import com.byazt.pza.C9544vf;
import com.byazt.pza.InterfaceC9543t;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.byazt.xml.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1066, 63})
public class C10763a {

    /* JADX INFO: renamed from: vf */
    public static final AtomicBoolean f49234vf = new AtomicBoolean(false);

    /* JADX INFO: renamed from: vf */
    public static void m52826vf() {
        AtomicBoolean atomicBoolean = f49234vf;
        if (atomicBoolean.get()) {
            return;
        }
        synchronized (C10763a.class) {
            try {
                if (atomicBoolean.compareAndSet(false, true)) {
                    m52823a().invokeHiddenApiRestrictions();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static InterfaceC9543t m52823a() {
        if (m52825t()) {
            return new FlippedV2Impl();
        }
        if (m52824dt()) {
            return new C9542a();
        }
        return new C9544vf();
    }

    /* JADX INFO: renamed from: t */
    private static boolean m52825t() {
        int i = Build.VERSION.SDK_INT;
        if (i < 30) {
            return i == 29 && Build.VERSION.PREVIEW_SDK_INT > 0;
        }
        return true;
    }

    /* JADX INFO: renamed from: dt */
    private static boolean m52824dt() {
        int i = Build.VERSION.SDK_INT;
        if (i < 28) {
            return i == 27 && Build.VERSION.PREVIEW_SDK_INT > 0;
        }
        return true;
    }
}
