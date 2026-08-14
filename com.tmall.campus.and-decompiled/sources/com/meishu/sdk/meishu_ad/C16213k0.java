package com.meishu.sdk.meishu_ad;

import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.meishu_ad.splash.C16264c;
import com.meishu.sdk.meishu_ad.splash.InterfaceC16262a;
import com.meishu.sdk.meishu_ad.splash.MeishuSplashRootView;
import com.meishu.sdk.meishu_ad.splash.SplashSkipView;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.k0 */
/* JADX INFO: compiled from: AdNative.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16213k0 extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C16264c f60576a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MeishuSplashRootView f60577b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC16262a f60578c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ SplashSkipView f60579d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C16276v f60580e;

    public C16213k0(C16276v c16276v, C16264c c16264c, MeishuSplashRootView meishuSplashRootView, InterfaceC16262a interfaceC16262a, SplashSkipView splashSkipView) {
        this.f60580e = c16276v;
        this.f60576a = c16264c;
        this.f60577b = meishuSplashRootView;
        this.f60578c = interfaceC16262a;
        this.f60579d = splashSkipView;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        C16276v.m72148a(this.f60580e, this.f60576a, this.f60577b, this.f60578c, this.f60579d);
    }
}
