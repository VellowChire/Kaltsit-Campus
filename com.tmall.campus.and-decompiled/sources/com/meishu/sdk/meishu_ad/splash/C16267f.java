package com.meishu.sdk.meishu_ad.splash;

import android.app.Activity;
import com.meishu.sdk.core.service.AbstractC16040a;
import com.meishu.sdk.core.utils.C16110p1;
import com.meishu.sdk.core.utils.C16129w;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.splash.f */
/* JADX INFO: compiled from: SplashPasterMonitor.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16267f extends AbstractC16040a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C16264c f60828a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C16129w f60829b;

    public C16267f(C16264c c16264c, C16129w c16129w) {
        this.f60828a = c16264c;
        this.f60829b = c16129w;
    }

    @Override // com.meishu.sdk.core.service.AbstractC16040a, com.meishu.sdk.core.service.InterfaceC16044e
    public void onActivityPause(Activity activity) {
        try {
            C16265d c16265d = this.f60828a.f60813b;
            C16129w c16129w = this.f60829b;
            boolean z = c16129w.f60335c;
            boolean z2 = c16129w.f60336d;
            if (!c16265d.getAppendInfo().getHasClicked().f60131b && !c16265d.getAppendInfo().isHasClickedSkip() && !c16265d.getAppendInfo().isHasTimeOver() && !z && !z2) {
                C16110p1.m71948a(c16265d.getEventUrl(), 25, 0, "");
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.meishu.sdk.core.service.AbstractC16040a, com.meishu.sdk.core.service.InterfaceC16044e
    public void onActivityResume(Activity activity) {
    }

    @Override // com.meishu.sdk.core.service.InterfaceC16044e
    public boolean onAppStateUpdate(boolean z) {
        return false;
    }
}
