package com.baidu.oauth.sdkbqt.auth;

import android.app.Activity;
import com.baidu.oauth.sdkbqt.p233a.C5835h;

/* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.auth.q */
/* JADX INFO: loaded from: classes2.dex */
public class RunnableC5854q implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5846i f21995a;

    public RunnableC5854q(C5846i c5846i) {
        this.f21995a = c5846i;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f21995a.f21967p != null) {
            C5835h.m18740a((Activity) this.f21995a.getContext());
            this.f21995a.f21967p.mo18825a();
        }
    }
}
