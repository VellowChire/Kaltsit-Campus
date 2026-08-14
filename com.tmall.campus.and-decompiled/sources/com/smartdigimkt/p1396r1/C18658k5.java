package com.smartdigimkt.p1396r1;

import android.view.View;
import android.widget.ImageView;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1415u1.InterfaceC19011k;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1439y1.C19221d;
import com.smartdigimkt.sdk.api.format.SDMNativeAdMediaViewListener;
import com.smartdigimkt.sdk.basead.p1406ui.SimplePlayerMediaView;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView;
import com.smartdigimkt.sdk.basead.p1406ui.web.WebProgressBarView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.k5 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18658k5 implements InterfaceC19011k {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18016a f68624a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC18074c f68625b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ SimplePlayerMediaView f68626c;

    public C18658k5(SimplePlayerMediaView simplePlayerMediaView, C18016a c18016a, AbstractC18074c abstractC18074c) {
        this.f68626c = simplePlayerMediaView;
        this.f68624a = c18016a;
        this.f68625b = abstractC18074c;
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: a */
    public final void mo77556a() {
        AbstractC18075d abstractC18075d;
        WebProgressBarView webProgressBarView;
        SimplePlayerMediaView simplePlayerMediaView = this.f68626c;
        if (simplePlayerMediaView.f69433e > 0 && (webProgressBarView = simplePlayerMediaView.f69431c) != null) {
            if (webProgressBarView.getVisibility() != 0) {
                this.f68626c.f69431c.setVisibility(0);
            }
            this.f68626c.f69431c.setProgress(100);
        }
        SDMNativeAdMediaViewListener sDMNativeAdMediaViewListener = this.f68626c.f69434f;
        if (sDMNativeAdMediaViewListener != null) {
            sDMNativeAdMediaViewListener.onVideoAdComplete();
        }
        ImageView imageView = this.f68626c.f69438j;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        C18016a c18016a = this.f68624a;
        if (c18016a == null || (abstractC18075d = c18016a.f66605r) == null || abstractC18075d.f66883e != 0) {
            return;
        }
        SimplePlayerMediaView simplePlayerMediaView2 = this.f68626c;
        String str = simplePlayerMediaView2.f69429a;
        C19221d c19221d = simplePlayerMediaView2.f69430b;
        BasePlayerView basePlayerView = c19221d == null ? null : c19221d.f70819h;
        if (basePlayerView != null) {
            basePlayerView.setClickable(false);
        }
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: a */
    public final void mo77557a(int i) {
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: b */
    public final void mo77560b() {
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: b */
    public final void mo77561b(long j) {
        C19221d c19221d;
        WebProgressBarView webProgressBarView;
        SimplePlayerMediaView simplePlayerMediaView = this.f68626c;
        if (simplePlayerMediaView.f69433e > 0 && (webProgressBarView = simplePlayerMediaView.f69431c) != null) {
            if (webProgressBarView.getVisibility() != 0) {
                this.f68626c.f69431c.setVisibility(0);
            }
            this.f68626c.f69431c.setProgress((int) ((j * 100.0d) / r0.f69433e));
        }
        SimplePlayerMediaView simplePlayerMediaView2 = this.f68626c;
        SDMNativeAdMediaViewListener sDMNativeAdMediaViewListener = simplePlayerMediaView2.f69434f;
        if (sDMNativeAdMediaViewListener != null) {
            sDMNativeAdMediaViewListener.onProgressUpdate(j, simplePlayerMediaView2.f69433e);
        }
        ImageView imageView = this.f68626c.f69438j;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        View view = this.f68626c.f69441m;
        if (view != null) {
            view.setVisibility(8);
        }
        SimplePlayerMediaView simplePlayerMediaView3 = this.f68626c;
        if (simplePlayerMediaView3.f69443o || (c19221d = simplePlayerMediaView3.f69430b) == null || simplePlayerMediaView3.f69436h.m78110a(simplePlayerMediaView3, c19221d.f70819h, 50, 0)) {
            return;
        }
        this.f68626c.f69430b.m78203b(2);
        this.f68626c.m77803b();
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: c */
    public final void mo77562c() {
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: d */
    public final void mo77563d() {
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: e */
    public final void mo77564e() {
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: f */
    public final void mo77565f() {
        ImageView imageView = this.f68626c.f69439k;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        ImageView imageView2 = this.f68626c.f69440l;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        C19221d c19221d = this.f68626c.f69430b;
        BasePlayerView basePlayerView = c19221d == null ? null : c19221d.f70819h;
        if (basePlayerView != null) {
            basePlayerView.setClickable(true);
        }
        SimplePlayerMediaView simplePlayerMediaView = this.f68626c;
        SDMNativeAdMediaViewListener sDMNativeAdMediaViewListener = simplePlayerMediaView.f69434f;
        if (sDMNativeAdMediaViewListener != null) {
            sDMNativeAdMediaViewListener.onVideoAdStartPlay(simplePlayerMediaView.f69433e);
        }
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: g */
    public final void mo77566g() {
        View.OnClickListener onClickListener;
        C19221d c19221d;
        BasePlayerView basePlayerView;
        BasePlayerView basePlayerView2;
        SimplePlayerMediaView simplePlayerMediaView = this.f68626c;
        if ((simplePlayerMediaView.f69449u || this.f68624a.f66605r.f66883e == 0) && (onClickListener = simplePlayerMediaView.f69442n) != null) {
            onClickListener.onClick(simplePlayerMediaView);
            return;
        }
        if (!String.valueOf(this.f68624a.f66589b).equals("0") || (c19221d = this.f68626c.f69430b) == null) {
            return;
        }
        BasePlayerView basePlayerView3 = c19221d.f70819h;
        if ((basePlayerView3 == null || !basePlayerView3.isPlayCompletion()) && (basePlayerView = this.f68626c.f69430b.f70819h) != null && basePlayerView.isPlaying()) {
            SimplePlayerMediaView simplePlayerMediaView2 = this.f68626c;
            simplePlayerMediaView2.f69443o = true;
            C19221d c19221d2 = simplePlayerMediaView2.f69430b;
            if (c19221d2 != null && (basePlayerView2 = c19221d2.f70819h) != null && basePlayerView2.isPlaying()) {
                simplePlayerMediaView2.f69430b.m78203b(1);
            }
            ImageView imageView = simplePlayerMediaView2.f69437i;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
        }
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: a */
    public final void mo77559a(C17633f c17633f) {
        SDMNativeAdMediaViewListener sDMNativeAdMediaViewListener = this.f68626c.f69434f;
        if (sDMNativeAdMediaViewListener != null) {
            sDMNativeAdMediaViewListener.onVideoError(c17633f.f65398a, c17633f.f65399b);
        }
        this.f68626c.f69443o = true;
        AbstractC19029h.m77915a(this.f68624a, this.f68625b, 2, c17633f.m76608a());
        if (this.f68626c.f69430b.m78198a() > 0) {
            SimplePlayerMediaView simplePlayerMediaView = this.f68626c;
            if (simplePlayerMediaView.f69438j != null) {
                WebProgressBarView webProgressBarView = simplePlayerMediaView.f69431c;
                if (webProgressBarView != null) {
                    webProgressBarView.setVisibility(8);
                }
                this.f68626c.f69438j.setVisibility(0);
                return;
            }
        }
        View view = this.f68626c.f69441m;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: a */
    public final void mo77558a(long j) {
        WebProgressBarView webProgressBarView;
        SimplePlayerMediaView simplePlayerMediaView = this.f68626c;
        simplePlayerMediaView.f69433e = j;
        if (j <= 0 || (webProgressBarView = simplePlayerMediaView.f69431c) == null) {
            return;
        }
        webProgressBarView.setVisibility(0);
    }
}
