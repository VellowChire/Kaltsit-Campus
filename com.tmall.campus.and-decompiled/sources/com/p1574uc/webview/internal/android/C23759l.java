package com.p1574uc.webview.internal.android;

import android.annotation.TargetApi;
import android.os.Build;
import com.p1574uc.webview.base.C23693f;
import com.p1574uc.webview.export.WebSettings;

/* JADX INFO: renamed from: com.uc.webview.internal.android.l */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
final class C23759l extends WebSettings {
    public C23759l(android.webkit.WebSettings webSettings) {
        this.mSettings = webSettings;
    }

    @Override // com.p1574uc.webview.export.WebSettings
    @TargetApi(14)
    public final synchronized void setTextZoom(int i) {
        this.mSettings.setTextZoom(i);
    }

    @Override // com.p1574uc.webview.export.WebSettings
    @TargetApi(14)
    public final synchronized int getTextZoom() {
        return this.mSettings.getTextZoom();
    }

    @Override // com.p1574uc.webview.export.WebSettings
    public final void setForceDark(int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            C23693f.m81560a(this.mSettings, "setForceDark", new Class[]{Integer.TYPE}, new Object[]{Integer.valueOf(i)});
        }
    }

    @Override // com.p1574uc.webview.export.WebSettings
    public final int getForceDark() {
        Integer num;
        if (Build.VERSION.SDK_INT < 29 || (num = (Integer) C23693f.m81559a(this.mSettings, "getForceDark")) == null) {
            return 1;
        }
        return num.intValue();
    }
}
