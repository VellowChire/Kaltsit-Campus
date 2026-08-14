package com.meishu.sdk.meishu_ad;

import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.view.SwipeView;
import com.meishu.sdk.meishu_ad.splash.C16264c;
import com.meishu.sdk.meishu_ad.splash.C16265d;
import com.meishu.sdk.meishu_ad.splash.InterfaceC16262a;
import com.meishu.sdk.meishu_ad.splash.SplashSkipView;
import com.meishu.sdk.platform.p1179ms.InterfaceC16465c;
import com.meishu.sdk.platform.p1179ms.splash.C16516g;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.m */
/* JADX INFO: compiled from: AdNative.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16220m implements SwipeView.OnSwipeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC16262a f60596a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C16264c f60597b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C16265d f60598c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ SplashSkipView f60599d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C16276v f60600e;

    public C16220m(C16276v c16276v, InterfaceC16262a interfaceC16262a, C16264c c16264c, C16265d c16265d, SplashSkipView splashSkipView) {
        this.f60600e = c16276v;
        this.f60596a = interfaceC16262a;
        this.f60597b = c16264c;
        this.f60598c = c16265d;
        this.f60599d = splashSkipView;
    }

    @Override // com.meishu.sdk.core.view.SwipeView.OnSwipeListener
    public void onSwipe() {
        try {
            if (((C16516g) this.f60596a).f61478e) {
                if (this.f60597b.getInteractionListener() != null) {
                    this.f60597b.getInteractionListener().onAdClicked();
                }
                InterfaceC16262a interfaceC16262a = this.f60596a;
                if (interfaceC16262a != null) {
                    ((C16516g) interfaceC16262a).f61481h = true;
                }
                if ((this.f60598c.getAct_type() & 128) != 128) {
                    this.f60597b.f60813b.setClkActType(32);
                } else {
                    this.f60597b.f60813b.setClkActType(128);
                }
                C16078f.m71862a((InterfaceC16465c) this.f60597b, true);
                C16276v.m72147a(this.f60600e, this.f60599d);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
