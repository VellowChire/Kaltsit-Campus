package com.p1574uc.webview.internal.android;

import com.p1574uc.webview.base.annotations.Interface;
import com.p1574uc.webview.export.SslErrorHandler;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Interface
class SslErrorHandlerAndroid extends SslErrorHandler {
    public SslErrorHandlerAndroid(android.webkit.SslErrorHandler sslErrorHandler) {
        this.mHandler = sslErrorHandler;
    }
}
