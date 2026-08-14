package com.p1574uc.webview.export;

import com.p1574uc.webview.base.annotations.Api;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Api
public interface JsPromptResult extends JsResult {
    @Override // com.p1574uc.webview.export.JsResult
    void cancel();

    @Override // com.p1574uc.webview.export.JsResult
    void confirm();

    void confirm(String str);
}
