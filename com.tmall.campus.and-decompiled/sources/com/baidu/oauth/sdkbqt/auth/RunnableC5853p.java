package com.baidu.oauth.sdkbqt.auth;

/* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.auth.p */
/* JADX INFO: loaded from: classes2.dex */
public class RunnableC5853p implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f21993a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5846i f21994b;

    public RunnableC5853p(C5846i c5846i, String str) {
        this.f21994b = c5846i;
        this.f21993a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f21994b.f21960i) {
            return;
        }
        super/*android.webkit.WebView*/.loadUrl(this.f21993a);
    }
}
