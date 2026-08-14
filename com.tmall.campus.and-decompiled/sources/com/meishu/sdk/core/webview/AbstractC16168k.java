package com.meishu.sdk.core.webview;

import com.meishu.sdk.core.webview.C16154a;
import com.meishu.sdk.core.webview.listener.InterfaceC16172c;
import com.meishu.sdk.core.webview.listener.InterfaceC16173d;

/* JADX INFO: renamed from: com.meishu.sdk.core.webview.k */
/* JADX INFO: compiled from: WebJsReadyChecker.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC16168k {

    /* JADX INFO: renamed from: a */
    public volatile Boolean f60426a = null;

    /* JADX INFO: renamed from: a */
    public final void m72055a(boolean z) {
        if (this.f60426a != null) {
            return;
        }
        this.f60426a = Boolean.valueOf(z);
        boolean zBooleanValue = this.f60426a.booleanValue();
        C16154a.a aVar = (C16154a.a) this;
        try {
            InterfaceC16173d interfaceC16173d = C16154a.this.f60390g;
            if (interfaceC16173d != null) {
                interfaceC16173d.onWebReady(zBooleanValue);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            InterfaceC16172c interfaceC16172c = C16154a.this.f60389f;
            if (interfaceC16172c != null) {
                interfaceC16172c.mo72056a(zBooleanValue);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
