package com.meishu.sdk.meishu_ad;

import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.view.SwipeView;
import com.meishu.sdk.meishu_ad.splash.C16264c;
import com.meishu.sdk.meishu_ad.splash.InterfaceC16262a;
import com.meishu.sdk.meishu_ad.splash.SplashSkipView;
import com.meishu.sdk.platform.p1179ms.InterfaceC16465c;
import com.meishu.sdk.platform.p1179ms.splash.C16516g;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.j */
/* JADX INFO: compiled from: AdNative.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16210j implements SwipeView.OnSwipeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC16262a f60562a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C16264c f60563b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ SplashSkipView f60564c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C16276v f60565d;

    public C16210j(C16276v c16276v, InterfaceC16262a interfaceC16262a, C16264c c16264c, SplashSkipView splashSkipView) {
        this.f60565d = c16276v;
        this.f60562a = interfaceC16262a;
        this.f60563b = c16264c;
        this.f60564c = splashSkipView;
    }

    @Override // com.meishu.sdk.core.view.SwipeView.OnSwipeListener
    public void onSwipe() {
        try {
            if (((C16516g) this.f60562a).f61478e) {
                if (this.f60563b.getInteractionListener() != null) {
                    this.f60563b.getInteractionListener().onAdClicked();
                }
                InterfaceC16262a interfaceC16262a = this.f60562a;
                if (interfaceC16262a != null) {
                    ((C16516g) interfaceC16262a).f61481h = true;
                }
                this.f60563b.f60813b.setClkActType(128);
                C16078f.m71862a((InterfaceC16465c) this.f60563b, true);
                C16276v.m72147a(this.f60565d, this.f60564c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
