package com.xiaomi.clientreport.manager;

import com.xiaomi.push.C24173aj;

/* JADX INFO: renamed from: com.xiaomi.clientreport.manager.f */
/* JADX INFO: loaded from: classes8.dex */
public class C24098f extends C24173aj.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24093a f75891a;

    public C24098f(C24093a c24093a) {
        this.f75891a = c24093a;
    }

    @Override // com.xiaomi.push.C24173aj.a
    /* JADX INFO: renamed from: a */
    public String mo83747a() {
        return "100889";
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f75891a.m83738b() > 0) {
            this.f75891a.f75883a.execute(new RunnableC24099g(this));
        }
    }
}
