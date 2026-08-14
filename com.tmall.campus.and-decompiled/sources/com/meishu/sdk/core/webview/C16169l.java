package com.meishu.sdk.core.webview;

import android.webkit.WebView;
import com.meishu.sdk.core.safe.RunnableC16036l;
import java.lang.ref.SoftReference;

/* JADX INFO: renamed from: com.meishu.sdk.core.webview.l */
/* JADX INFO: compiled from: WebViewClient.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16169l extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SoftReference f60427a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C16177m f60428b;

    public C16169l(C16177m c16177m, SoftReference softReference) {
        this.f60428b = c16177m;
        this.f60427a = softReference;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        try {
            this.f60428b.m72057a((WebView) this.f60427a.get());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
