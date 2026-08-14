package com.meishu.sdk.meishu_ad.splash;

import android.app.Activity;
import com.meishu.sdk.core.service.AbstractC16040a;
import com.meishu.sdk.core.webview.C16183s;
import com.meishu.sdk.meishu_ad.view.ViewContainer;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.splash.j */
/* JADX INFO: compiled from: SplashTempUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16271j extends AbstractC16040a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C16273l f60840a;

    public C16271j(C16273l c16273l) {
        this.f60840a = c16273l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m72137a() {
        ViewContainer viewContainer = this.f60840a.f60843a;
        if (viewContainer != null) {
            viewContainer.setVisibility(0);
        }
    }

    @Override // com.meishu.sdk.core.service.AbstractC16040a, com.meishu.sdk.core.service.InterfaceC16044e
    public void onActivityPause(Activity activity) {
        ViewContainer viewContainer;
        C16273l c16273l = this.f60840a;
        if (activity != c16273l.f60846d || (viewContainer = c16273l.f60843a) == null) {
            return;
        }
        viewContainer.setVisibility(4);
    }

    @Override // com.meishu.sdk.core.service.AbstractC16040a, com.meishu.sdk.core.service.InterfaceC16044e
    public void onActivityResume(Activity activity) {
        C16183s c16183s;
        C16273l c16273l = this.f60840a;
        if (activity != c16273l.f60846d || c16273l.f60843a == null || (c16183s = c16273l.f60844b) == null) {
            return;
        }
        try {
            c16183s.f60452a.post(new Runnable() { // from class: com.meishu.sdk.meishu_ad.splash.j$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m72137a();
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.core.service.InterfaceC16044e
    public boolean onAppStateUpdate(boolean z) {
        return true;
    }
}
