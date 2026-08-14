package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1341i1.AbstractC18053r;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1372n2.C18330l;
import com.smartdigimkt.p1390q1.C18491c;
import com.smartdigimkt.p1396r1.C18759y3;
import com.smartdigimkt.p1396r1.InterfaceC18766z3;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes6.dex */
public class MraidMediaView extends BaseMediaATView {

    /* JADX INFO: renamed from: k */
    public MraidContainerView f69315k;

    /* JADX INFO: renamed from: l */
    public InterfaceC18766z3 f69316l;

    /* JADX INFO: renamed from: m */
    public boolean f69317m;

    /* JADX INFO: renamed from: n */
    public boolean f69318n;

    /* JADX INFO: renamed from: o */
    public boolean f69319o;

    /* JADX INFO: renamed from: p */
    public final C18491c f69320p;

    public MraidMediaView(Context context) {
        this(context, null, null, null, null);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseMediaATView
    public void destroy() {
        super.destroy();
        MraidContainerView mraidContainerView = this.f69315k;
        if (mraidContainerView != null) {
            mraidContainerView.release();
        }
    }

    public void fireAudioVolumeChange(boolean z) {
        MraidContainerView mraidContainerView = this.f69315k;
        if (mraidContainerView != null) {
            mraidContainerView.fireAudioVolumeChange(z);
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseMediaATView
    public void init(int i, int i2, int i3) {
        super.init(i, i2, i3);
        MraidContainerView mraidContainerView = new MraidContainerView(getContext(), this.f69072a, this.f69074c, this.f69320p, new C18759y3(this));
        this.f69315k = mraidContainerView;
        mraidContainerView.init();
        FrameLayout frameLayout = this.f69079h;
        if (frameLayout == null || this.f69315k == null) {
            return;
        }
        frameLayout.removeAllViews();
        this.f69079h.addView(this.f69315k, new ViewGroup.LayoutParams(-1, -1));
        View viewInflate = LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_include_4_element_with_feedback", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) null);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        this.f69079h.addView(viewInflate, layoutParams);
        new C18330l(this.f69072a, this.f69074c).m77342a(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f69318n = true;
        synchronized (this) {
            if (this.f69317m && this.f69318n && !this.f69319o) {
                this.f69319o = true;
                AbstractC19029h.m77921a(this.f69072a, this.f69074c);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f69318n = false;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        MraidContainerView mraidContainerView = this.f69315k;
        if (mraidContainerView != null) {
            mraidContainerView.fireMraidIsViewable(z);
        }
    }

    public void setMraidWebViewListener(InterfaceC18766z3 interfaceC18766z3) {
        this.f69316l = interfaceC18766z3;
    }

    public MraidMediaView(Context context, AbstractC18074c abstractC18074c, C18016a c18016a, AbstractC18053r abstractC18053r, C18491c c18491c) {
        super(context, abstractC18074c, c18016a, abstractC18053r);
        this.f69320p = c18491c;
    }
}
