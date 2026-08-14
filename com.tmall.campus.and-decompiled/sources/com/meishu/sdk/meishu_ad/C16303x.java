package com.meishu.sdk.meishu_ad;

import android.view.View;
import com.meishu.sdk.core.safe.ViewOnClickListenerC16039o;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.meishu_ad.splash.C16264c;
import com.meishu.sdk.meishu_ad.splash.InterfaceC16262a;
import com.meishu.sdk.meishu_ad.splash.SplashSkipView;
import com.meishu.sdk.platform.p1179ms.InterfaceC16465c;
import com.meishu.sdk.platform.p1179ms.splash.C16516g;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.x */
/* JADX INFO: compiled from: AdNative.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16303x extends ViewOnClickListenerC16039o {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC16262a f61109a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C16264c f61110b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ SplashSkipView f61111c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C16276v f61112d;

    public C16303x(C16276v c16276v, InterfaceC16262a interfaceC16262a, C16264c c16264c, SplashSkipView splashSkipView) {
        this.f61112d = c16276v;
        this.f61109a = interfaceC16262a;
        this.f61110b = c16264c;
        this.f61111c = splashSkipView;
    }

    @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
    public void safeOnClick(View view) {
        try {
            if (((C16516g) this.f61109a).f61478e) {
                if (this.f61110b.getInteractionListener() != null && this.f61110b.f60813b.getCbc() == 0) {
                    this.f61110b.getInteractionListener().onAdClicked();
                }
                InterfaceC16262a interfaceC16262a = this.f61109a;
                if (interfaceC16262a != null) {
                    ((C16516g) interfaceC16262a).f61481h = true;
                }
                this.f61110b.f60813b.setClkActType(2);
                C16078f.m71862a((InterfaceC16465c) this.f61110b, true);
                C16276v.m72147a(this.f61112d, this.f61111c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
