package com.meishu.sdk.meishu_ad;

import android.view.View;
import com.meishu.sdk.core.safe.ViewOnClickListenerC16039o;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.meishu_ad.splash.C16264c;
import com.meishu.sdk.meishu_ad.splash.InterfaceC16262a;
import com.meishu.sdk.meishu_ad.splash.SplashSkipView;
import com.meishu.sdk.platform.p1179ms.InterfaceC16465c;
import com.meishu.sdk.platform.p1179ms.splash.C16516g;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.b */
/* JADX INFO: compiled from: AdNative.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16186b extends ViewOnClickListenerC16039o {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C16264c f60486a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC16262a f60487b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ SplashSkipView f60488c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C16276v f60489d;

    public C16186b(C16276v c16276v, C16264c c16264c, InterfaceC16262a interfaceC16262a, SplashSkipView splashSkipView) {
        this.f60489d = c16276v;
        this.f60486a = c16264c;
        this.f60487b = interfaceC16262a;
        this.f60488c = splashSkipView;
    }

    @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
    public void safeOnClick(View view) {
        if (this.f60486a.getInteractionListener() != null && this.f60486a.f60813b.getCbc() == 0) {
            this.f60486a.getInteractionListener().onAdClicked();
        }
        InterfaceC16262a interfaceC16262a = this.f60487b;
        if (interfaceC16262a != null) {
            ((C16516g) interfaceC16262a).f61481h = true;
        }
        this.f60486a.f60813b.setClkActType(2);
        C16078f.m71862a((InterfaceC16465c) this.f60486a, true);
        C16276v.m72147a(this.f60489d, this.f60488c);
    }
}
