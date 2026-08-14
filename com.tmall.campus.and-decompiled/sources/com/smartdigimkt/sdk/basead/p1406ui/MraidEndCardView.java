package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.RelativeLayout;
import com.smartdigimkt.p1296b2.C17532a;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1390q1.C18491c;
import com.smartdigimkt.p1396r1.C18745w3;
import com.smartdigimkt.p1396r1.InterfaceC18752x3;
import com.smartdigimkt.p1396r1.ViewOnClickListenerC18738v3;
import com.smartdigimkt.p1442y4.AbstractC19247k;

/* JADX INFO: loaded from: classes6.dex */
public class MraidEndCardView extends BaseEndCardView {

    /* JADX INFO: renamed from: e */
    public MraidContainerView f69312e;

    /* JADX INFO: renamed from: f */
    public InterfaceC18752x3 f69313f;

    /* JADX INFO: renamed from: g */
    public final C18491c f69314g;

    public MraidEndCardView(Context context, AbstractC18074c abstractC18074c, C18016a c18016a, C18491c c18491c) {
        super(context, abstractC18074c, c18016a);
        this.f69314g = c18491c;
        setId(AbstractC19247k.m78322a(getContext(), "myoffer_end_card_id", "id"));
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseEndCardView
    /* JADX INFO: renamed from: a */
    public final void mo77740a() {
        MraidContainerView mraidContainerView = this.f69312e;
        if (mraidContainerView != null) {
            mraidContainerView.release();
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseEndCardView
    public Drawable getBgDrawable() {
        return new C17532a();
    }

    public void init(boolean z) {
        if (this.f69069b.f66605r.f66883e == 0) {
            setOnClickListener(new ViewOnClickListenerC18738v3(this));
        }
        this.f69312e = new MraidContainerView(getContext(), this.f69068a, this.f69069b, this.f69314g, new C18745w3(this));
        this.f69312e.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        addView(this.f69312e);
        this.f69312e.setNeedRegisterVolumeChangeReceiver(true);
        this.f69312e.init();
        if (z) {
            this.f69312e.loadMraidWebView(1);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        MraidContainerView mraidContainerView = this.f69312e;
        if (mraidContainerView != null) {
            mraidContainerView.fireMraidIsViewable(z);
        }
    }

    public void setEndCardListener(InterfaceC18752x3 interfaceC18752x3) {
        this.f69313f = interfaceC18752x3;
    }
}
