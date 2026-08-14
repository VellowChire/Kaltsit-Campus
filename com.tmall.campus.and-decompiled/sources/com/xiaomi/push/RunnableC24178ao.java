package com.xiaomi.push;

import com.xiaomi.push.C24176am;

/* JADX INFO: renamed from: com.xiaomi.push.ao */
/* JADX INFO: loaded from: classes8.dex */
public class RunnableC24178ao implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24176am.b f76071a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24176am f76072a;

    public RunnableC24178ao(C24176am c24176am, C24176am.b bVar) {
        this.f76072a = c24176am;
        this.f76071a = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f76072a.m84050a(this.f76071a);
    }
}
