package com.smartdigimkt.sdk.basead.p1406ui.animplayerview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.smartdigimkt.p1385p3.C18478m;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1415u1.C19015o;
import com.smartdigimkt.p1415u1.InterfaceC19013m;
import com.smartdigimkt.sdk.basead.p1406ui.WrapRoundImageView;
import com.smartdigimkt.sdk.core.common.res.image.RecycleImageView;

/* JADX INFO: loaded from: classes6.dex */
public class ViewPagerAnimPlayerView extends BaseMainAnimPlayerView {

    /* JADX INFO: renamed from: B */
    public RecycleImageView f69530B;

    /* JADX INFO: renamed from: C */
    public InterfaceC19013m f69531C;

    /* JADX INFO: renamed from: D */
    public boolean f69532D;

    public ViewPagerAnimPlayerView(Context context) {
        this(context, null);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BaseMainAnimPlayerView
    /* JADX INFO: renamed from: a */
    public final void mo77806a(Context context) {
        RecycleImageView recycleImageView = new RecycleImageView(context);
        this.f69530B = recycleImageView;
        recycleImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        addView(this.f69530B, -1, -1);
        WrapRoundImageView wrapRoundImageView = new WrapRoundImageView(getContext().getApplicationContext());
        WrapRoundImageView wrapRoundImageView2 = new WrapRoundImageView(getContext().getApplicationContext());
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        wrapRoundImageView.setScaleType(scaleType);
        wrapRoundImageView2.setScaleType(scaleType);
        C18478m.m77456a(getContext()).m77460a(new C18480o(1, this.f69504w), getResources().getDisplayMetrics().widthPixels, getResources().getDisplayMetrics().heightPixels, new C19015o(this, wrapRoundImageView, wrapRoundImageView2));
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BaseAnimPlayerView
    /* JADX INFO: renamed from: b */
    public final void mo77807b() {
        InterfaceC19013m interfaceC19013m = this.f69531C;
        if (interfaceC19013m != null) {
            interfaceC19013m.release();
            this.f69531C = null;
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BaseAnimPlayerView
    /* JADX INFO: renamed from: c */
    public final void mo77808c() {
        InterfaceC19013m interfaceC19013m = this.f69531C;
        if (interfaceC19013m != null) {
            interfaceC19013m.start();
        } else {
            this.f69532D = true;
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BaseAnimPlayerView
    /* JADX INFO: renamed from: d */
    public final void mo77809d() {
        InterfaceC19013m interfaceC19013m = this.f69531C;
        if (interfaceC19013m != null) {
            interfaceC19013m.stop();
        }
    }

    public ViewPagerAnimPlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ViewPagerAnimPlayerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BaseAnimPlayerView
    /* JADX INFO: renamed from: a */
    public final void mo77805a() {
        InterfaceC19013m interfaceC19013m = this.f69531C;
        if (interfaceC19013m != null) {
            interfaceC19013m.pause();
        }
    }
}
