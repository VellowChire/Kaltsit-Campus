package com.meishu.sdk.core.utils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.o1 */
/* JADX INFO: compiled from: ThreadSerialManager.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16107o1 {

    /* JADX INFO: renamed from: a */
    public final List<Runnable> f60240a;

    /* JADX INFO: renamed from: b */
    public Object f60241b;

    /* JADX INFO: renamed from: c */
    public int f60242c;

    /* JADX INFO: renamed from: d */
    public volatile boolean f60243d;

    public C16107o1() {
        this(null, 2);
    }

    public C16107o1(Object obj, int i) {
        this.f60241b = new Object();
        this.f60242c = 2;
        if (i > 0) {
            this.f60242c = i;
        } else {
            this.f60242c = Integer.MAX_VALUE;
        }
        this.f60240a = Collections.synchronizedList(new ArrayList());
    }

    /* JADX INFO: renamed from: a */
    public final void m71937a() {
        try {
            Runnable runnable = this.f60240a.get(0);
            try {
                synchronized (this.f60241b) {
                    try {
                        runnable.run();
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            this.f60240a.remove(runnable);
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
    }
}
