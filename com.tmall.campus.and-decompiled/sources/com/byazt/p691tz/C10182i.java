package com.byazt.p691tz;

import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: renamed from: com.byazt.tz.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 263, 73})
public class C10182i {

    /* JADX INFO: renamed from: vf */
    public static InterfaceC9804fj f46033vf;

    /* JADX INFO: renamed from: vf */
    public static void m49727vf(AbstractRunnableC10183mj abstractRunnableC10183mj) {
        abstractRunnableC10183mj.m49731vf(10);
        m49723i().executeFastTask(abstractRunnableC10183mj);
    }

    /* JADX INFO: renamed from: vf */
    public static ExecutorService m49726vf() {
        return m49723i().getIoExecutor();
    }

    /* JADX INFO: renamed from: a */
    public static void m49719a(AbstractRunnableC10183mj abstractRunnableC10183mj) {
        m49726vf().execute(abstractRunnableC10183mj);
    }

    /* JADX INFO: renamed from: vf */
    public static void m49728vf(AbstractRunnableC10183mj abstractRunnableC10183mj, int i) {
        abstractRunnableC10183mj.m49731vf(i);
        m49726vf().execute(abstractRunnableC10183mj);
    }

    /* JADX INFO: renamed from: a */
    public static ExecutorService m49718a() {
        return m49723i().getNormalExecutor();
    }

    /* JADX INFO: renamed from: t */
    public static void m49725t(AbstractRunnableC10183mj abstractRunnableC10183mj) {
        m49718a().execute(abstractRunnableC10183mj);
    }

    /* JADX INFO: renamed from: a */
    public static void m49720a(AbstractRunnableC10183mj abstractRunnableC10183mj, int i) {
        abstractRunnableC10183mj.m49731vf(i);
        m49723i().getAIDLExecutor().execute(abstractRunnableC10183mj);
    }

    /* JADX INFO: renamed from: t */
    public static ExecutorService m49724t() {
        return m49726vf();
    }

    /* JADX INFO: renamed from: dt */
    public static void m49722dt(AbstractRunnableC10183mj abstractRunnableC10183mj) {
        m49723i().executeFastTask(abstractRunnableC10183mj);
    }

    /* JADX INFO: renamed from: i */
    private static InterfaceC9804fj m49723i() {
        if (f46033vf == null) {
            f46033vf = (InterfaceC9804fj) C9619dt.getService("thread_service");
        }
        return f46033vf;
    }

    /* JADX INFO: renamed from: dt */
    public static ScheduledExecutorService m49721dt() {
        return m49723i().getScheduledThreadPool();
    }
}
