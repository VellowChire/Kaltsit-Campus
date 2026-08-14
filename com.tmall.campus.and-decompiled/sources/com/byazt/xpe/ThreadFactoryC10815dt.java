package com.byazt.xpe;

import android.text.TextUtils;
import com.byazt.p403ha.C8099t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.xpe.InterfaceC10814a;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.byazt.xpe.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1005, 71})
public class ThreadFactoryC10815dt implements ThreadFactory {

    /* JADX INFO: renamed from: vf */
    public static final AtomicInteger f49298vf = new AtomicInteger(1);

    /* JADX INFO: renamed from: a */
    public final ThreadGroup f49299a;

    /* JADX INFO: renamed from: dt */
    public final String f49300dt;

    /* JADX INFO: renamed from: i */
    public final InterfaceC10814a.vf f49301i;

    /* JADX INFO: renamed from: t */
    public final AtomicInteger f49302t = new AtomicInteger(1);

    public ThreadFactoryC10815dt(InterfaceC10814a.vf vfVar, String str) {
        ThreadGroup threadGroup;
        this.f49301i = vfVar;
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager != null) {
            threadGroup = securityManager.getThreadGroup();
        } else {
            threadGroup = Thread.currentThread().getThreadGroup();
        }
        this.f49299a = threadGroup;
        if (TextUtils.isEmpty(str)) {
            this.f49300dt = "ttdefault-" + f49298vf.getAndIncrement() + "-thread-";
            return;
        }
        this.f49300dt = str + f49298vf.getAndIncrement() + "-thread-";
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        C8099t c8099t = new C8099t(this.f49299a, runnable, this.f49300dt + this.f49302t.getAndIncrement(), 0L);
        if (c8099t.isDaemon()) {
            c8099t.setDaemon(false);
        }
        InterfaceC10814a.vf vfVar = this.f49301i;
        if (vfVar != null && vfVar.m52866vf() == InterfaceC10814a.vf.LOW.m52866vf()) {
            c8099t.setPriority(1);
        } else if (c8099t.getPriority() != 5) {
            c8099t.setPriority(3);
        } else {
            c8099t.setPriority(5);
        }
        return c8099t;
    }
}
