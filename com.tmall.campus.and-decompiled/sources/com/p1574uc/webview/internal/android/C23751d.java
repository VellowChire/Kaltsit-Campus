package com.p1574uc.webview.internal.android;

import com.p1574uc.webview.export.JsPromptResult;

/* JADX INFO: renamed from: com.uc.webview.internal.android.d */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
final class C23751d implements JsPromptResult {

    /* JADX INFO: renamed from: a */
    private android.webkit.JsPromptResult f74279a;

    public C23751d(android.webkit.JsPromptResult jsPromptResult) {
        this.f74279a = jsPromptResult;
    }

    @Override // com.p1574uc.webview.export.JsPromptResult, com.p1574uc.webview.export.JsResult
    public final void cancel() {
        this.f74279a.cancel();
    }

    @Override // com.p1574uc.webview.export.JsPromptResult, com.p1574uc.webview.export.JsResult
    public final void confirm() {
        this.f74279a.confirm();
    }

    @Override // com.p1574uc.webview.export.JsPromptResult
    public final void confirm(String str) {
        this.f74279a.confirm(str);
    }
}
