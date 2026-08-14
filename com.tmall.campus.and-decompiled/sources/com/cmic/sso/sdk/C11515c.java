package com.cmic.sso.sdk;

import com.mobile.auth.O0O0O;

/* JADX INFO: renamed from: com.cmic.sso.sdk.c */
/* JADX INFO: loaded from: classes4.dex */
public class C11515c {

    /* JADX INFO: renamed from: a */
    private final String f52462a = "LockManager";

    /* JADX INFO: renamed from: b */
    private final Object f52463b = new Object();

    /* JADX INFO: renamed from: c */
    private volatile boolean f52464c = false;

    /* JADX INFO: renamed from: a */
    public void m55693a() {
        O0O0O.O00000Oo("LockManager", "unLockPre");
        synchronized (this.f52463b) {
            try {
                this.f52464c = false;
                this.f52463b.notify();
            } catch (Exception e) {
                e.printStackTrace();
                O0O0O.O000000o("LockManager", "unLock error ");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m55694a(long j) {
        synchronized (this.f52463b) {
            if (this.f52464c) {
                O0O0O.O00000Oo("LockManager", "wait for pre");
                try {
                    this.f52463b.wait(j);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                this.f52464c = true;
            } else {
                this.f52464c = true;
            }
        }
    }
}
