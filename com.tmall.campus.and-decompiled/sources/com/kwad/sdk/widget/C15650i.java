package com.kwad.sdk.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15608ca;
import com.kwad.sdk.utils.C15626n;

/* JADX INFO: renamed from: com.kwad.sdk.widget.i */
/* JADX INFO: loaded from: classes5.dex */
public final class C15650i {
    private final C15608ca baQ;
    private final InterfaceC15652k btG;
    private boolean btI;
    private boolean btJ;
    private ViewTreeObserver.OnScrollChangedListener btL;
    private final View mView;

    /* JADX INFO: renamed from: ph */
    private final int f59730ph;
    private float btH = 0.1f;
    private boolean btK = true;

    public C15650i(View view, InterfaceC15652k interfaceC15652k) {
        this.mView = view;
        this.btG = interfaceC15652k;
        this.baQ = new C15608ca(view);
        this.f59730ph = C15626n.getScreenHeight(view.getContext());
    }

    /* JADX INFO: renamed from: cG */
    public final void m71526cG(boolean z) {
        this.btK = z;
    }

    public final void setVisiblePercent(float f) {
        this.btH = f;
    }

    public final float getVisiblePercent() {
        return this.btH;
    }

    /* JADX INFO: renamed from: d */
    public final void m71527d(int i, int i2, int i3, int i4) {
        this.btJ = false;
        if (this.btI || (i3 | i4) != 0 || (i | i2) == 0) {
            return;
        }
        this.btJ = true;
        this.btI = true;
    }

    /* JADX INFO: renamed from: XM */
    public final void m71525XM() {
        if (this.btJ) {
            m71524qZ();
        }
    }

    public final void onAttachedToWindow() {
        m71517Pr();
    }

    public final void onDetachedFromWindow() {
        m71518Ps();
        this.btI = false;
    }

    /* JADX INFO: renamed from: qZ */
    private void m71524qZ() {
        if (this.btK) {
            m71519XN();
        }
    }

    /* JADX INFO: renamed from: XN */
    private void m71519XN() {
        if (m71520XO()) {
            m71522aZ();
        } else {
            m71518Ps();
            m71517Pr();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: aZ */
    public void m71522aZ() {
        try {
            m71518Ps();
            InterfaceC15652k interfaceC15652k = this.btG;
            if (interfaceC15652k != null) {
                interfaceC15652k.mo65425H(this.mView);
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: XO */
    public boolean m71520XO() {
        if (this.baQ.m71317Xh() && Math.abs(this.baQ.brw.height() - this.mView.getHeight()) <= this.mView.getHeight() * (1.0f - this.btH) && this.mView.getHeight() > 0 && this.mView.getWidth() > 0) {
            Rect rect = this.baQ.brw;
            if (rect.bottom > 0 && rect.top < this.f59730ph) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Pr */
    private void m71517Pr() {
        if (this.btL == null) {
            this.btL = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.kwad.sdk.widget.i.1
                @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                public final void onScrollChanged() {
                    if (C15650i.this.m71520XO()) {
                        C15650i.this.m71522aZ();
                    }
                }
            };
            ViewTreeObserver viewTreeObserver = this.mView.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.addOnScrollChangedListener(this.btL);
            }
        }
    }

    /* JADX INFO: renamed from: Ps */
    private void m71518Ps() {
        if (this.btL == null) {
            return;
        }
        try {
            ViewTreeObserver viewTreeObserver = this.mView.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnScrollChangedListener(this.btL);
            }
            this.btL = null;
        } catch (Exception e) {
            C14994c.printStackTrace(e);
        }
    }
}
