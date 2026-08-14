package com.kwad.sdk.crash;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.crash.C15269g;
import com.kwad.sdk.crash.handler.AnrHandler;
import com.kwad.sdk.crash.handler.C15281a;
import com.kwad.sdk.crash.handler.C15283c;
import com.kwad.sdk.crash.handler.C15284d;
import com.kwad.sdk.crash.handler.NativeCrashHandler;
import com.kwad.sdk.crash.model.message.ExceptionMessage;
import com.kwad.sdk.crash.p1142a.C15261a;
import com.kwad.sdk.crash.p1143b.C15263a;
import com.kwad.sdk.crash.report.AbstractC15304c;
import com.kwad.sdk.crash.report.C15303b;
import com.kwad.sdk.crash.report.C15307f;
import com.kwad.sdk.crash.report.C15308g;
import com.kwad.sdk.crash.utils.C15323e;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15554ai;
import com.kwad.sdk.utils.C15621i;
import java.io.File;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.kwad.sdk.crash.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C15262b {
    private static volatile boolean bdw = false;
    private static volatile boolean bdx = false;
    private static volatile boolean bdy = false;
    private static Handler aqd = new Handler(Looper.getMainLooper());
    private static final AtomicBoolean ISLOADED = new AtomicBoolean(false);
    private static final String[] bdz = {"c++_shared", "plt-base", "plt-unwind", "exception-handler"};
    private static boolean bdA = false;
    private static boolean bdB = false;

    /* JADX INFO: renamed from: PO */
    public static boolean m69597PO() {
        if (ISLOADED.get()) {
            return true;
        }
        try {
            for (String str : bdz) {
                C14994c.m68247d("AnrAndNativeExceptionCollector", "loadExceptionLibSo load " + str);
                System.loadLibrary(str);
            }
            ISLOADED.set(true);
            return true;
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
            C14994c.m68256w("AnrAndNativeExceptionCollector", "loadExceptionLibSo fail\n" + Log.getStackTraceString(th));
            ISLOADED.set(false);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m69607a(@NonNull C15265c c15265c) {
        if (c15265c.context == null || bdy) {
            return;
        }
        bdy = true;
        try {
            C15323e.init(c15265c.context);
            C15261a.init(c15265c.context, c15265c.bdP);
            C15267e.m69696Qd().m69704a(c15265c);
            m69611cv(c15265c.context);
            m69600PR();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m69608b(C15265c c15265c) {
        bdA = c15265c.bdA;
        bdB = c15265c.bdB;
        if (m69610cu(c15265c.context)) {
            return;
        }
        if (bdA || bdB) {
            C15269g.m69708a(c15265c, new C15269g.a() { // from class: com.kwad.sdk.crash.b.1
                @Override // com.kwad.sdk.crash.C15269g.a
                /* JADX INFO: renamed from: PY */
                public final void mo69615PY() {
                    GlobalThreadPools.m69226Oi().execute(new Runnable() { // from class: com.kwad.sdk.crash.b.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                C15262b.m69598PP();
                                C15262b.m69601PS();
                            } catch (Throwable th) {
                                ServiceProvider.reportSdkCaughtException(th);
                            }
                        }
                    });
                }

                @Override // com.kwad.sdk.crash.C15269g.a
                /* JADX INFO: renamed from: rc */
                public final void mo69616rc() {
                    C14994c.m68256w("AnrAndNativeExceptionCollector", "ExceptionSoLoadHelper.init fail");
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: PP */
    public static void m69598PP() {
        C14994c.m68256w("AnrAndNativeExceptionCollector", "ExceptionSoLoadHelper.init onLoad：enableAnrReport:" + bdA + " *enableNativeReport" + bdB);
        if (bdA) {
            m69599PQ();
        }
        if (bdB) {
            m69609b(false, "/sdcard/");
        }
    }

    /* JADX INFO: renamed from: cu */
    private static boolean m69610cu(Context context) {
        return context == null || C15554ai.m70934dq(context) >= 3;
    }

    /* JADX INFO: renamed from: u */
    public static void m69613u(@NonNull final Throwable th) {
        C15621i.execute(new Runnable() { // from class: com.kwad.sdk.crash.b.2
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (C15263a.m69627v(th)) {
                        C15281a.handleCaughtException(th);
                    }
                } catch (Throwable th2) {
                    C14994c.printStackTrace(th2);
                }
            }
        });
    }

    /* JADX INFO: renamed from: cv */
    private static void m69611cv(Context context) {
        C15283c.m69716Qs().init(C15261a.m69593Qn(), new InterfaceC15268f() { // from class: com.kwad.sdk.crash.b.3
            @Override // com.kwad.sdk.crash.InterfaceC15268f
            /* JADX INFO: renamed from: a */
            public final void mo63085a(int i, ExceptionMessage exceptionMessage) {
                C15267e.m69696Qd().m69705b(i, exceptionMessage);
            }
        }, new AbstractC15304c() { // from class: com.kwad.sdk.crash.b.4
            @Override // com.kwad.sdk.crash.report.InterfaceC15306e
            /* JADX INFO: renamed from: a */
            public final void mo69618a(ExceptionMessage exceptionMessage, @Nullable CountDownLatch countDownLatch) {
                m69773a(exceptionMessage, 1, countDownLatch);
            }

            @Override // com.kwad.sdk.crash.report.InterfaceC15306e
            /* JADX INFO: renamed from: PZ */
            public final File mo69617PZ() {
                return new File(C15261a.m69592Qm(), "java_crash/upload");
            }
        });
        Thread.setDefaultUncaughtExceptionHandler(new C15284d(context));
    }

    /* JADX INFO: renamed from: PQ */
    private static void m69599PQ() {
        AnrHandler.getInstance().init(C15261a.m69594Qo(), new InterfaceC15268f() { // from class: com.kwad.sdk.crash.b.5
            @Override // com.kwad.sdk.crash.InterfaceC15268f
            /* JADX INFO: renamed from: a */
            public final void mo63085a(int i, ExceptionMessage exceptionMessage) {
                C15267e.m69696Qd().m69705b(i, exceptionMessage);
            }
        }, new AbstractC15304c() { // from class: com.kwad.sdk.crash.b.6
            @Override // com.kwad.sdk.crash.report.InterfaceC15306e
            /* JADX INFO: renamed from: a */
            public final void mo69618a(ExceptionMessage exceptionMessage, @Nullable CountDownLatch countDownLatch) {
                if (exceptionMessage == null || TextUtils.isEmpty(exceptionMessage.mCrashDetail) || !C15263a.m69626gr(exceptionMessage.mCrashDetail)) {
                    return;
                }
                C14994c.m68249e("AnrAndNativeExceptionCollector", "ANR true upload:" + exceptionMessage.mCrashDetail);
                m69773a(exceptionMessage, 3, countDownLatch);
            }

            @Override // com.kwad.sdk.crash.report.InterfaceC15306e
            /* JADX INFO: renamed from: PZ */
            public final File mo69617PZ() {
                return new File(C15261a.m69592Qm(), "anr_log/upload");
            }
        });
    }

    /* JADX INFO: renamed from: b */
    private static void m69609b(boolean z, String str) {
        if (C15261a.m69591A(C15261a.m69595Qp())) {
            NativeCrashHandler.getInstance().init(C15261a.m69595Qp(), false, str, new AbstractC15304c() { // from class: com.kwad.sdk.crash.b.7
                @Override // com.kwad.sdk.crash.report.InterfaceC15306e
                /* JADX INFO: renamed from: a */
                public final void mo69618a(ExceptionMessage exceptionMessage, @Nullable CountDownLatch countDownLatch) {
                    try {
                        C14994c.m68247d("AnrAndNativeExceptionCollector", "Native upload");
                        if (exceptionMessage == null) {
                            C14994c.m68256w("AnrAndNativeExceptionCollector", "Native upload but msg is null");
                            return;
                        }
                        if (C15263a.m69625gq(exceptionMessage.mThreadName) || C15263a.m69626gr(exceptionMessage.mCrashDetail)) {
                            C14994c.m68247d("AnrAndNativeExceptionCollector", "true upload msg:" + exceptionMessage.mCrashDetail);
                            m69773a(exceptionMessage, 4, countDownLatch);
                        }
                    } catch (Throwable unused) {
                    }
                }

                @Override // com.kwad.sdk.crash.report.InterfaceC15306e
                /* JADX INFO: renamed from: PZ */
                public final File mo69617PZ() {
                    return new File(C15261a.m69592Qm(), "native_crash_log/upload");
                }
            });
        }
    }

    /* JADX INFO: renamed from: PR */
    private static synchronized void m69600PR() {
        if (!bdw) {
            bdw = true;
            C15621i.schedule(new Runnable() { // from class: com.kwad.sdk.crash.b.8
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C15262b.m69602PT();
                    } catch (Throwable unused) {
                    }
                }
            }, C15266d.bee, TimeUnit.SECONDS);
        }
    }

    /* JADX INFO: renamed from: PS */
    public static synchronized void m69601PS() {
        if (!bdx) {
            bdx = true;
            C15621i.schedule(new Runnable() { // from class: com.kwad.sdk.crash.b.9
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C15262b.m69603PU();
                    } catch (Throwable unused) {
                    }
                }
            }, C15266d.bee, TimeUnit.SECONDS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: PT */
    public static void m69602PT() {
        m69604PV();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: PU */
    public static void m69603PU() {
        if (bdA) {
            m69605PW();
        }
        if (bdB) {
            m69606PX();
        }
    }

    /* JADX INFO: renamed from: PV */
    private static void m69604PV() {
        C14994c.m68247d("AnrAndNativeExceptionCollector", "reportJavaException");
        C15307f c15307f = new C15307f();
        c15307f.m69780a(C15283c.m69716Qs().getUploader());
        c15307f.mo69778D(C15261a.m69593Qn());
    }

    /* JADX INFO: renamed from: PW */
    private static void m69605PW() {
        C14994c.m68247d("AnrAndNativeExceptionCollector", "reportAnrException");
        C15303b c15303b = new C15303b();
        c15303b.m69780a(AnrHandler.getInstance().getUploader());
        c15303b.mo69778D(C15261a.m69594Qo());
    }

    /* JADX INFO: renamed from: PX */
    private static void m69606PX() {
        C14994c.m68247d("AnrAndNativeExceptionCollector", "reportNativeException");
        C15308g c15308g = new C15308g();
        c15308g.m69780a(NativeCrashHandler.getInstance().getUploader());
        c15308g.mo69778D(C15261a.m69595Qp());
    }
}
