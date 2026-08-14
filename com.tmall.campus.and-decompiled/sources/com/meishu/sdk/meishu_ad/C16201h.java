package com.meishu.sdk.meishu_ad;

import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.view.SwipeView;
import com.meishu.sdk.meishu_ad.splash.C16264c;
import com.meishu.sdk.meishu_ad.splash.InterfaceC16262a;
import com.meishu.sdk.meishu_ad.splash.SplashSkipView;
import com.meishu.sdk.platform.p1179ms.InterfaceC16465c;
import com.meishu.sdk.platform.p1179ms.splash.C16516g;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.h */
/* JADX INFO: compiled from: AdNative.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16201h implements SwipeView.OnSwipeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC16262a f60527a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C16264c f60528b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ SplashSkipView f60529c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C16276v f60530d;

    public C16201h(C16276v c16276v, InterfaceC16262a interfaceC16262a, C16264c c16264c, SplashSkipView splashSkipView) {
        this.f60530d = c16276v;
        this.f60527a = interfaceC16262a;
        this.f60528b = c16264c;
        this.f60529c = splashSkipView;
    }

    @Override // com.meishu.sdk.core.view.SwipeView.OnSwipeListener
    public void onSwipe() {
        try {
            if (((C16516g) this.f60527a).f61478e) {
                if (this.f60528b.getInteractionListener() != null) {
                    this.f60528b.getInteractionListener().onAdClicked();
                }
                InterfaceC16262a interfaceC16262a = this.f60527a;
                if (interfaceC16262a != null) {
                    ((C16516g) interfaceC16262a).f61481h = true;
                }
                this.f60528b.f60813b.setClkActType(32);
                C16078f.m71862a((InterfaceC16465c) this.f60528b, true);
                C16276v.m72147a(this.f60530d, this.f60529c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
