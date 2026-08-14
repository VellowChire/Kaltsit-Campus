package com.kwad.components.core.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.utils.C15609cb;
import com.kwad.sdk.utils.HandlerC15610cc;
import com.kwad.sdk.widget.KSFrameLayout;

/* JADX INFO: renamed from: com.kwad.components.core.widget.a */
/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"ViewConstructor"})
public final class C14202a extends KSFrameLayout implements HandlerC15610cc.a {
    private a avj;
    private boolean avk;
    private boolean avl;
    private int avm;
    private boolean avn;
    private long avo;
    private boolean avp;
    private final float avq;
    private final int avr;

    /* JADX INFO: renamed from: bZ */
    private final View f59525bZ;

    /* JADX INFO: renamed from: ca */
    private final HandlerC15610cc f59526ca;

    /* JADX INFO: renamed from: com.kwad.components.core.widget.a$a */
    public interface a {
        /* JADX INFO: renamed from: aD */
        void mo59156aD();

        /* JADX INFO: renamed from: ae */
        void mo59157ae();

        /* JADX INFO: renamed from: af */
        void mo59158af();

        /* JADX INFO: renamed from: b */
        void mo59159b(View view);

        void onWindowFocusChanged(boolean z);
    }

    public C14202a(Context context, View view) {
        super(context, view);
        this.f59526ca = new HandlerC15610cc(this);
        this.avm = 5;
        this.f59525bZ = view;
        setLayoutParams(new ViewGroup.LayoutParams(1, 1));
        float fM68178Kd = C14969e.m68178Kd();
        this.avq = fM68178Kd;
        setVisiblePercent(fM68178Kd);
        float fM68180Kf = C14969e.m68180Kf();
        this.avr = (int) ((fM68180Kf < 0.0f ? 1.0f : fM68180Kf) * 1000.0f);
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout, com.kwad.sdk.widget.InterfaceC15652k
    /* JADX INFO: renamed from: H */
    public final void mo65425H(View view) {
        a aVar;
        a aVar2;
        super.mo65425H(view);
        if (this.avr == 0 && (aVar2 = this.avj) != null) {
            aVar2.mo59159b(view);
            return;
        }
        if (!this.avn) {
            this.avn = true;
            this.avo = System.currentTimeMillis();
            m65456zK();
            m65455zJ();
            return;
        }
        if (System.currentTimeMillis() - this.avo <= this.avr || (aVar = this.avj) == null) {
            return;
        }
        aVar.mo59159b(view);
        m65456zK();
    }

    /* JADX INFO: renamed from: zJ */
    private void m65455zJ() {
        a aVar;
        if (this.avr == 0 && (aVar = this.avj) != null) {
            aVar.mo59159b(this.f59525bZ);
            return;
        }
        Message messageObtainMessage = this.f59526ca.obtainMessage();
        messageObtainMessage.what = 2;
        this.f59526ca.sendMessageDelayed(messageObtainMessage, this.avr);
    }

    public final void setViewCallback(a aVar) {
        this.avj = aVar;
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout, android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        C14994c.m68247d("AdExposureView", "onWindowFocusChanged hasWindowFocus:" + z);
        a aVar = this.avj;
        if (aVar != null) {
            aVar.onWindowFocusChanged(z);
        }
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    /* JADX INFO: renamed from: ae */
    public final void mo59080ae() {
        super.mo59080ae();
        this.avm = 5;
        this.avk = false;
        this.avn = false;
        m65457zL();
        C14994c.m68247d("ceshi", "onViewAttached");
        a aVar = this.avj;
        if (aVar != null) {
            aVar.mo59157ae();
        }
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    /* JADX INFO: renamed from: af */
    public final void mo59666af() {
        super.mo59666af();
        m65456zK();
        this.avm = 0;
        this.avo = 0L;
        this.avk = true;
        a aVar = this.avj;
        if (aVar != null) {
            aVar.mo59158af();
        }
    }

    /* JADX INFO: renamed from: zK */
    private void m65456zK() {
        this.f59526ca.removeCallbacksAndMessages(null);
        this.avl = false;
    }

    /* JADX INFO: renamed from: zL */
    private void m65457zL() {
        if (this.avl) {
            return;
        }
        this.avl = true;
        this.f59526ca.sendEmptyMessage(1);
    }

    /* JADX INFO: renamed from: zM */
    public final void m65458zM() {
        m65457zL();
    }

    @Override // com.kwad.sdk.utils.HandlerC15610cc.a
    /* JADX INFO: renamed from: a */
    public final void mo59165a(Message message) {
        if (this.avk) {
            return;
        }
        int i = message.what;
        if (i != 1) {
            if (i != 2) {
                return;
            }
            if (C15609cb.m71318a(this.f59525bZ, (int) (this.avq * 100.0f), false)) {
                a aVar = this.avj;
                if (aVar != null) {
                    aVar.mo59159b(this.f59525bZ);
                    return;
                }
                return;
            }
            this.avm = 5;
            this.f59526ca.sendEmptyMessage(1);
            return;
        }
        if (C15609cb.m71318a(this.f59525bZ, (int) (this.avq * 100.0f), false)) {
            m65456zK();
            if (this.avn) {
                a aVar2 = this.avj;
                if (aVar2 != null) {
                    aVar2.mo59159b(this.f59525bZ);
                }
            } else {
                this.avn = true;
                this.avo = System.currentTimeMillis();
                m65455zJ();
            }
            this.avp = false;
            HandlerC15610cc handlerC15610cc = this.f59526ca;
            int i2 = this.avm;
            this.avm = i2 - 1;
            handlerC15610cc.sendEmptyMessageDelayed(1, i2 > 0 ? 100L : 500L);
            return;
        }
        a aVar3 = this.avj;
        if (aVar3 != null && !this.avp) {
            aVar3.mo59156aD();
        }
        this.avp = true;
        HandlerC15610cc handlerC15610cc2 = this.f59526ca;
        int i3 = this.avm;
        this.avm = i3 - 1;
        handlerC15610cc2.sendEmptyMessageDelayed(1, i3 > 0 ? 100L : 500L);
    }
}
