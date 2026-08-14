package com.baidu.oauth.sdkbqt.auth;

/* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.auth.r */
/* JADX INFO: loaded from: classes2.dex */
public class RunnableC5855r implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5846i f21996a;

    public RunnableC5855r(C5846i c5846i) {
        this.f21996a = c5846i;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f21996a.f21963l != null) {
            this.f21996a.f21963l.setVisibility(8);
        }
        this.f21996a.f21957f.f21981a = this.f21996a.f21966o.f21984b;
        if (this.f21996a.f21959h != null) {
            this.f21996a.f21959h.setVisibility(0);
        }
    }
}
