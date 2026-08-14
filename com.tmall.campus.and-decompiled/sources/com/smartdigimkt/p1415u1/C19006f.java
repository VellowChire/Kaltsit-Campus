package com.smartdigimkt.p1415u1;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.animation.AlphaAnimation;
import com.anythink.core.common.inner.p124b.C4691b;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1385p3.InterfaceC18477l;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1448z4.RunnableC19308c;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BaseAnimPlayerView;

/* JADX INFO: renamed from: com.smartdigimkt.u1.f */
/* JADX INFO: loaded from: classes6.dex */
public final class C19006f implements InterfaceC18477l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f70151a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f70152b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ BaseAnimPlayerView f70153c;

    public C19006f(BaseAnimPlayerView baseAnimPlayerView, int i, int i2) {
        this.f70153c = baseAnimPlayerView;
        this.f70151a = i;
        this.f70152b = i2;
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76465a(String str, Bitmap bitmap) {
        if (TextUtils.equals(str, this.f70153c.f69504w)) {
            this.f70153c.f69506y.setBitmapAndResize(bitmap, this.f70151a, this.f70152b);
            C19202e.m78157a().m78165c(new RunnableC19308c(this.f70153c.getContext(), bitmap, new C19005e(this)));
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.3f, 1.0f);
            alphaAnimation.setFillAfter(true);
            alphaAnimation.setDuration(100L);
            this.f70153c.f69506y.startAnimation(alphaAnimation);
            this.f70153c.f69505x.startAnimation(alphaAnimation);
        }
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76464a(String str) {
        this.f70153c.mo77811a(new C17633f(C4691b.f13857l, C4691b.f13832T));
    }
}
