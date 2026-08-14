package com.smartdigimkt.sdk.basead.p1406ui.component.emdcardimprove;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.smartdigimkt.p1289a2.ViewOnClickListenerC17467a;
import com.smartdigimkt.p1289a2.ViewOnClickListenerC17468b;
import com.smartdigimkt.p1289a2.ViewOnClickListenerC17469c;
import com.smartdigimkt.p1409t1.C18955h;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.ScanningAnimButton;
import com.smartdigimkt.sdk.basead.p1406ui.component.RoundImageView;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes6.dex */
public class RPSecondEndCardView extends SecondEndCardView {

    /* JADX INFO: renamed from: i */
    public C18955h f69624i;

    public RPSecondEndCardView(Context context) {
        super(context);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.component.emdcardimprove.SecondEndCardView
    /* JADX INFO: renamed from: a */
    public final void mo77819a() {
        super.mo77819a();
        RoundImageView roundImageView = this.f69646b;
        if (roundImageView != null) {
            roundImageView.setRadiusInDip(12);
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.component.emdcardimprove.SecondEndCardView
    /* JADX INFO: renamed from: b */
    public final void mo77820b() {
        RelativeLayout relativeLayout = this.f69645a;
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new ViewOnClickListenerC17467a(this));
        }
        ScanningAnimButton scanningAnimButton = this.f69650f;
        if (scanningAnimButton != null) {
            scanningAnimButton.setOnClickListener(new ViewOnClickListenerC17468b(this));
        }
        setOnClickListener(new ViewOnClickListenerC17469c(this));
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.component.emdcardimprove.SecondEndCardView
    public int getLayoutInflateID() {
        return AbstractC19247k.m78322a(getContext(), "myoffer_endcard_improve_rp_second_endcard", DinamicConstant.DEFAULT_TEMPLATE_TYPE);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.component.emdcardimprove.SecondEndCardView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ScanningAnimButton scanningAnimButton = this.f69650f;
        if (scanningAnimButton == null) {
            return;
        }
        C18955h c18955h = this.f69624i;
        if (c18955h != null) {
            c18955h.stop();
        }
        C18955h c18955h2 = new C18955h(scanningAnimButton);
        this.f69624i = c18955h2;
        c18955h2.start();
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.component.emdcardimprove.SecondEndCardView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stopAnimation();
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i == 0) {
            C18955h c18955h = this.f69624i;
            if (c18955h != null) {
                c18955h.mo77583a();
                return;
            }
            return;
        }
        C18955h c18955h2 = this.f69624i;
        if (c18955h2 != null) {
            c18955h2.pause();
        }
    }

    public void stopAnimation() {
        C18955h c18955h = this.f69624i;
        if (c18955h != null) {
            c18955h.stop();
            this.f69624i = null;
        }
    }

    public RPSecondEndCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public RPSecondEndCardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
