package com.xiaomi.clientreport.manager;

import com.xiaomi.push.C24173aj;

/* JADX INFO: renamed from: com.xiaomi.clientreport.manager.d */
/* JADX INFO: loaded from: classes8.dex */
public class C24096d extends C24173aj.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24093a f75889a;

    public C24096d(C24093a c24093a) {
        this.f75889a = c24093a;
    }

    @Override // com.xiaomi.push.C24173aj.a
    /* JADX INFO: renamed from: a */
    public String mo83747a() {
        return "100888";
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f75889a.m83728a() > 0) {
            this.f75889a.f75883a.execute(new RunnableC24097e(this));
        }
    }
}
