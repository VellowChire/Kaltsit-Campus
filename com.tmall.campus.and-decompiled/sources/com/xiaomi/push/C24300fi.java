package com.xiaomi.push;

/* JADX INFO: renamed from: com.xiaomi.push.fi */
/* JADX INFO: loaded from: classes8.dex */
public class C24300fi extends Thread {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24299fh f76658a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24300fi(C24299fh c24299fh, String str) {
        super(str);
        this.f76658a = c24299fh;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            this.f76658a.f76654a.m84845a();
        } catch (Exception e) {
            this.f76658a.m84941c(9, e);
        }
    }
}
