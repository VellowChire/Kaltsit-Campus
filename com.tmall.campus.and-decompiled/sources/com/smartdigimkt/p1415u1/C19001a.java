package com.smartdigimkt.p1415u1;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import com.anythink.core.common.inner.p124b.C4691b;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1385p3.InterfaceC18477l;
import com.smartdigimkt.sdk.basead.p1406ui.WrapRoundImageView;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.AlbumScaleAnimPlayerView;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.scale.AlbumScaleAnimatorView;

/* JADX INFO: renamed from: com.smartdigimkt.u1.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C19001a implements InterfaceC18477l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AlbumScaleAnimPlayerView f70146a;

    public C19001a(AlbumScaleAnimPlayerView albumScaleAnimPlayerView) {
        this.f70146a = albumScaleAnimPlayerView;
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76465a(String str, Bitmap bitmap) {
        if (TextUtils.equals(str, this.f70146a.f69504w)) {
            AlbumScaleAnimPlayerView albumScaleAnimPlayerView = this.f70146a;
            if (albumScaleAnimPlayerView.f69496B == null) {
                albumScaleAnimPlayerView.f69496B = new AlbumScaleAnimatorView(this.f70146a.getContext().getApplicationContext());
                AlbumScaleAnimPlayerView albumScaleAnimPlayerView2 = this.f70146a;
                albumScaleAnimPlayerView2.f69496B.setBitmapResources(albumScaleAnimPlayerView2.f69498D);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams.addRule(13);
                AlbumScaleAnimPlayerView albumScaleAnimPlayerView3 = this.f70146a;
                albumScaleAnimPlayerView3.addView((View) albumScaleAnimPlayerView3.f69496B, layoutParams);
                this.f70146a.f69496B.addMainView(bitmap, new WrapRoundImageView[0]);
            }
            AlbumScaleAnimPlayerView albumScaleAnimPlayerView4 = this.f70146a;
            if (albumScaleAnimPlayerView4.f69497C) {
                albumScaleAnimPlayerView4.f69497C = false;
                InterfaceC19013m interfaceC19013m = albumScaleAnimPlayerView4.f69496B;
                if (interfaceC19013m != null) {
                    interfaceC19013m.start();
                }
            }
        }
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76464a(String str) {
        this.f70146a.mo77811a(new C17633f(C4691b.f13857l, C4691b.f13832T));
    }
}
