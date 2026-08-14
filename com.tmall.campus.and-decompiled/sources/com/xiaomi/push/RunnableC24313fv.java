package com.xiaomi.push;

/* JADX INFO: renamed from: com.xiaomi.push.fv */
/* JADX INFO: loaded from: classes8.dex */
public class RunnableC24313fv implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC24310fs f76717a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f76718a;

    public RunnableC24313fv(AbstractC24310fs abstractC24310fs, String str) {
        this.f76717a = abstractC24310fs;
        this.f76718a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        C24234ct.m84345a().m84352a(this.f76718a, true);
    }
}
