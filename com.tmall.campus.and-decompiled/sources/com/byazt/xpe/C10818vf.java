package com.byazt.xpe;

import com.byazt.p675tg.InterfaceC10114vf;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: renamed from: com.byazt.xpe.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1005, 16})
public class C10818vf {

    /* JADX INFO: renamed from: a */
    public static volatile ThreadPoolExecutor f49310a;

    /* JADX INFO: renamed from: dt */
    public static volatile ScheduledExecutorService f49311dt;

    /* JADX INFO: renamed from: t */
    public static volatile ThreadPoolExecutor f49313t;

    /* JADX INFO: renamed from: vf */
    public static volatile C10818vf f49314vf;

    /* JADX INFO: renamed from: i */
    public static final ConcurrentHashMap<String, AbstractRunnableC10817t> f49312i = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: w */
    public static final ConcurrentHashMap<String, AbstractRunnableC10817t> f49315w = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: vf */
    public static C10818vf m52872vf() {
        if (f49314vf == null) {
            synchronized (C10818vf.class) {
                try {
                    if (f49314vf == null) {
                        f49314vf = new C10818vf();
                    }
                } finally {
                }
            }
        }
        return f49314vf;
    }

    private C10818vf() {
        f49310a = C10816i.m52869vf();
        f49313t = C10816i.m52867a();
        f49311dt = C10816i.m52868t();
    }

    /* JADX INFO: renamed from: vf */
    public void m52873vf(AbstractRunnableC10817t abstractRunnableC10817t) {
        if (abstractRunnableC10817t == null) {
            throw new IllegalArgumentException("param is not be null");
        }
        if (f49310a != null) {
            f49310a.execute(abstractRunnableC10817t);
        }
    }
}
