package com.p1574uc.webview.export;

import android.os.Handler;
import com.p1574uc.webview.base.annotations.Api;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Api
public class SslErrorHandler extends Handler {
    protected android.webkit.SslErrorHandler mHandler = null;

    public void proceed() {
        this.mHandler.proceed();
    }

    public void cancel() {
        this.mHandler.cancel();
    }
}
