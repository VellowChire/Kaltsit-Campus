package com.baidu.oauth.sdkbqt.auth;

/* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.auth.s */
/* JADX INFO: loaded from: classes2.dex */
public class RunnableC5856s implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5846i f21997a;

    public RunnableC5856s(C5846i c5846i) {
        this.f21997a = c5846i;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f21997a.f21963l != null) {
            this.f21997a.f21963l.setVisibility(8);
        }
        if (this.f21997a.f21958g != null) {
            this.f21997a.f21958g.setVisibility(0);
        }
    }
}
