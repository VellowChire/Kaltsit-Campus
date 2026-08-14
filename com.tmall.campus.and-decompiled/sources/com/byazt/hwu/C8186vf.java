package com.byazt.hwu;

import android.os.Handler;
import android.os.Looper;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.util.MethodUtils;

/* JADX INFO: renamed from: com.byazt.hwu.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1198, 16})
public class C8186vf {

    /* JADX INFO: renamed from: a */
    public static Object f35650a;

    /* JADX INFO: renamed from: vf */
    public static Class f35651vf;

    /* JADX INFO: renamed from: vf */
    public static final Object m37095vf() {
        if (f35650a == null) {
            try {
                synchronized (C8186vf.class) {
                    try {
                        if (f35650a == null) {
                            if (f35651vf == null) {
                                f35651vf = Class.forName("android.app.ActivityThread");
                            }
                            f35650a = MethodUtils.invokeStaticMethod(f35651vf, "currentActivityThread", new Object[0]);
                        }
                        if (f35650a == null && Looper.myLooper() != Looper.getMainLooper()) {
                            final Object obj = new Object();
                            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.byazt.hwu.vf.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    try {
                                        try {
                                            Object unused = C8186vf.f35650a = MethodUtils.invokeStaticMethod(C8186vf.f35651vf, "currentActivityThread", new Object[0]);
                                            synchronized (obj) {
                                                obj.notify();
                                            }
                                        } catch (Exception e) {
                                            ZeusLogger.errReport(ZeusLogger.TAG, "ActivityThreadHelper main looper invoke currentActivityThread failed.", e);
                                            synchronized (obj) {
                                                obj.notify();
                                            }
                                        }
                                    } catch (Throwable th) {
                                        synchronized (obj) {
                                            obj.notify();
                                            throw th;
                                        }
                                    }
                                }
                            });
                            if (f35650a == null) {
                                synchronized (obj) {
                                    try {
                                        obj.wait(5000L);
                                    } catch (InterruptedException e) {
                                        ZeusLogger.errReport(ZeusLogger.TAG, "ActivityThreadHelper currentActivityThread interruptedException failed.", e);
                                    }
                                }
                            }
                        }
                    } finally {
                    }
                }
            } catch (Exception e2) {
                ZeusLogger.errReport(ZeusLogger.TAG, "ActivityThreadHelper currentActivityThread failed.", e2);
            }
        }
        return f35650a;
    }
}
