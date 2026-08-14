package com.baidu.oauth.sdkbqt.view;

/* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.view.f */
/* JADX INFO: loaded from: classes2.dex */
public class RunnableC5873f implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ViewOnClickListenerC5872e f22027a;

    public RunnableC5873f(ViewOnClickListenerC5872e viewOnClickListenerC5872e) {
        this.f22027a = viewOnClickListenerC5872e;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f22027a.f22025a.setVisibility(4);
        this.f22027a.f22026b.oauthWebView.reload();
    }
}
