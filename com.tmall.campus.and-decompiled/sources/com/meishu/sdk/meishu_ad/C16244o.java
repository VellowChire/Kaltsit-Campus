package com.meishu.sdk.meishu_ad;

import android.view.View;
import com.meishu.sdk.core.safe.ViewOnClickListenerC16039o;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.meishu_ad.splash.C16264c;
import com.meishu.sdk.meishu_ad.splash.InterfaceC16262a;
import com.meishu.sdk.meishu_ad.splash.SplashSkipView;
import com.meishu.sdk.platform.p1179ms.InterfaceC16465c;
import com.meishu.sdk.platform.p1179ms.splash.C16516g;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.o */
/* JADX INFO: compiled from: AdNative.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16244o extends ViewOnClickListenerC16039o {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC16262a f60725a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C16264c f60726b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ SplashSkipView f60727c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C16276v f60728d;

    public C16244o(C16276v c16276v, InterfaceC16262a interfaceC16262a, C16264c c16264c, SplashSkipView splashSkipView) {
        this.f60728d = c16276v;
        this.f60725a = interfaceC16262a;
        this.f60726b = c16264c;
        this.f60727c = splashSkipView;
    }

    @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
    public void safeOnClick(View view) {
        InterfaceC16262a interfaceC16262a = this.f60725a;
        if (interfaceC16262a == null || !((C16516g) interfaceC16262a).f61478e) {
            return;
        }
        if (this.f60726b.getInteractionListener() != null && this.f60726b.f60813b.getCbc() == 0) {
            this.f60726b.getInteractionListener().onAdClicked();
        }
        InterfaceC16262a interfaceC16262a2 = this.f60725a;
        if (interfaceC16262a2 != null) {
            ((C16516g) interfaceC16262a2).f61481h = true;
        }
        this.f60726b.f60813b.setClkActType(2);
        C16078f.m71862a((InterfaceC16465c) this.f60726b, true);
        C16276v.m72147a(this.f60728d, this.f60727c);
    }
}
