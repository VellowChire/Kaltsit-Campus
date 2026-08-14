package com.meishu.sdk.meishu_ad.splash;

import android.view.View;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.service.C16043d;
import com.meishu.sdk.core.service.InterfaceC16044e;
import com.meishu.sdk.core.utils.C16129w;
import com.meishu.sdk.core.utils.LogUtil;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.splash.g */
/* JADX INFO: compiled from: SplashPasterMonitor.java */
/* JADX INFO: loaded from: classes5.dex */
public class ViewOnAttachStateChangeListenerC16268g implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC16044e f60830a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C16129w f60831b;

    public ViewOnAttachStateChangeListenerC16268g(InterfaceC16044e interfaceC16044e, C16129w c16129w) {
        this.f60830a = interfaceC16044e;
        this.f60831b = c16129w;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        LogUtil.dev("SPM", "adRoot detached");
        C16043d.m71788b(this.f60830a);
        C16129w c16129w = this.f60831b;
        c16129w.getClass();
        try {
            if (c16129w.f60337e) {
                AdSdk.getContext().unregisterReceiver(c16129w.f60334b);
            }
        } catch (Throwable th) {
            LogUtil.dev("HW", th);
        }
    }
}
