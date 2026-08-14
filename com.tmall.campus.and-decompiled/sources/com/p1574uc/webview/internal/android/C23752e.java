package com.p1574uc.webview.internal.android;

import com.p1574uc.webview.export.JsResult;

/* JADX INFO: renamed from: com.uc.webview.internal.android.e */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
final class C23752e implements JsResult {

    /* JADX INFO: renamed from: a */
    private android.webkit.JsResult f74280a;

    public C23752e(android.webkit.JsResult jsResult) {
        this.f74280a = jsResult;
    }

    @Override // com.p1574uc.webview.export.JsResult
    public final void cancel() {
        this.f74280a.cancel();
    }

    @Override // com.p1574uc.webview.export.JsResult
    public final void confirm() {
        this.f74280a.confirm();
    }
}
