package com.smartdigimkt.p1396r1;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.smartdigimkt.p1385p3.InterfaceC18477l;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1448z4.RunnableC19308c;
import com.smartdigimkt.sdk.basead.p1406ui.AsseblemCardSplashATView;
import com.smartdigimkt.sdk.basead.p1406ui.WrapRoundImageView;
import com.smartdigimkt.sdk.basead.p1406ui.component.RoundImageView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.g */
/* JADX INFO: loaded from: classes6.dex */
public final class C18620g implements InterfaceC18477l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ FrameLayout f68577a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ WrapRoundImageView f68578b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ RoundImageView f68579c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AsseblemCardSplashATView f68580d;

    public C18620g(AsseblemCardSplashATView asseblemCardSplashATView, FrameLayout frameLayout, WrapRoundImageView wrapRoundImageView, RoundImageView roundImageView) {
        this.f68580d = asseblemCardSplashATView;
        this.f68577a = frameLayout;
        this.f68578b = wrapRoundImageView;
        this.f68579c = roundImageView;
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76464a(String str) {
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76465a(String str, Bitmap bitmap) {
        if (TextUtils.equals(str, this.f68580d.f69039c.f66774f)) {
            this.f68577a.post(new RunnableC18604e(this, bitmap));
            C19202e.m78157a().m78165c(new RunnableC19308c(this.f68580d.getContext(), bitmap, new C18612f(this)));
        }
    }
}
