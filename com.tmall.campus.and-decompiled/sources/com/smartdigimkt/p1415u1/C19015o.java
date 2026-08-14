package com.smartdigimkt.p1415u1;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import com.anythink.core.common.inner.p124b.C4691b;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1385p3.InterfaceC18477l;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1448z4.RunnableC19308c;
import com.smartdigimkt.sdk.basead.p1406ui.WrapRoundImageView;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.ViewPagerAnimPlayerView;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.viewpager.VpMainImgAnimatorView;

/* JADX INFO: renamed from: com.smartdigimkt.u1.o */
/* JADX INFO: loaded from: classes6.dex */
public final class C19015o implements InterfaceC18477l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WrapRoundImageView f70160a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ WrapRoundImageView f70161b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ViewPagerAnimPlayerView f70162c;

    public C19015o(ViewPagerAnimPlayerView viewPagerAnimPlayerView, WrapRoundImageView wrapRoundImageView, WrapRoundImageView wrapRoundImageView2) {
        this.f70162c = viewPagerAnimPlayerView;
        this.f70160a = wrapRoundImageView;
        this.f70161b = wrapRoundImageView2;
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76465a(String str, Bitmap bitmap) {
        if (TextUtils.equals(str, this.f70162c.f69504w)) {
            ViewPagerAnimPlayerView viewPagerAnimPlayerView = this.f70162c;
            if (viewPagerAnimPlayerView.f69530B != null && bitmap != null) {
                C19202e.m78157a().m78165c(new RunnableC19308c(viewPagerAnimPlayerView.getContext(), bitmap, new C19014n(this)));
            }
            ViewPagerAnimPlayerView viewPagerAnimPlayerView2 = this.f70162c;
            if (viewPagerAnimPlayerView2.f69531C == null) {
                viewPagerAnimPlayerView2.f69531C = new VpMainImgAnimatorView(this.f70162c.getContext().getApplicationContext());
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams.addRule(13);
                ((View) this.f70162c.f69531C).setLayoutParams(layoutParams);
                ViewPagerAnimPlayerView viewPagerAnimPlayerView3 = this.f70162c;
                viewPagerAnimPlayerView3.addView((View) viewPagerAnimPlayerView3.f69531C);
                this.f70162c.f69531C.addMainView(bitmap, this.f70160a, this.f70161b);
            }
            ViewPagerAnimPlayerView viewPagerAnimPlayerView4 = this.f70162c;
            if (viewPagerAnimPlayerView4.f69532D) {
                viewPagerAnimPlayerView4.f69532D = false;
                InterfaceC19013m interfaceC19013m = viewPagerAnimPlayerView4.f69531C;
                if (interfaceC19013m != null) {
                    interfaceC19013m.start();
                }
            }
        }
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76464a(String str) {
        this.f70162c.mo77811a(new C17633f(C4691b.f13857l, C4691b.f13832T));
    }
}
