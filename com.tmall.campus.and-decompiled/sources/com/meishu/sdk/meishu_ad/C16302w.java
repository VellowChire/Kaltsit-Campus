package com.meishu.sdk.meishu_ad;

import android.view.View;
import com.meishu.sdk.core.safe.ViewOnClickListenerC16039o;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.meishu_ad.splash.C16264c;
import com.meishu.sdk.meishu_ad.splash.InterfaceC16262a;
import com.meishu.sdk.meishu_ad.splash.SplashSkipView;
import com.meishu.sdk.platform.p1179ms.InterfaceC16465c;
import com.meishu.sdk.platform.p1179ms.splash.C16516g;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.w */
/* JADX INFO: compiled from: AdNative.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16302w extends ViewOnClickListenerC16039o {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C16264c f61105a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC16262a f61106b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ SplashSkipView f61107c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C16276v f61108d;

    public C16302w(C16276v c16276v, C16264c c16264c, InterfaceC16262a interfaceC16262a, SplashSkipView splashSkipView) {
        this.f61108d = c16276v;
        this.f61105a = c16264c;
        this.f61106b = interfaceC16262a;
        this.f61107c = splashSkipView;
    }

    @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
    public void safeOnClick(View view) {
        if (this.f61105a.getInteractionListener() != null && this.f61105a.f60813b.getCbc() == 0) {
            this.f61105a.getInteractionListener().onAdClicked();
        }
        InterfaceC16262a interfaceC16262a = this.f61106b;
        if (interfaceC16262a != null) {
            ((C16516g) interfaceC16262a).f61481h = true;
        }
        this.f61105a.f60813b.setClkActType(1);
        C16078f.m71862a((InterfaceC16465c) this.f61105a, false);
        C16276v.m72147a(this.f61108d, this.f61107c);
    }
}
