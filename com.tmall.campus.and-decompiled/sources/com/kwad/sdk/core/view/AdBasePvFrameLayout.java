package com.kwad.sdk.core.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.utils.C15608ca;
import com.kwad.sdk.utils.C15626n;
import com.kwad.sdk.widget.InterfaceC15653l;

/* JADX INFO: loaded from: classes5.dex */
public class AdBasePvFrameLayout extends AdBaseFrameLayout {
    private long alC;
    private float baM;
    private boolean baN;
    private boolean baO;
    private ViewTreeObserver.OnScrollChangedListener baP;
    private C15608ca baQ;

    /* JADX INFO: renamed from: eW */
    private InterfaceC15653l f59653eW;

    /* JADX INFO: renamed from: ph */
    private int f59654ph;

    /* JADX INFO: renamed from: qD */
    private ViewTreeObserver f59655qD;

    public AdBasePvFrameLayout(@NonNull Context context) {
        super(context);
        this.alC = 500L;
        this.baM = 0.1f;
        this.baO = true;
        init();
    }

    public AdBasePvFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.alC = 500L;
        this.baM = 0.1f;
        this.baO = true;
        init();
    }

    public AdBasePvFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.alC = 500L;
        this.baM = 0.1f;
        this.baO = true;
        init();
    }

    private void init() {
        this.baQ = new C15608ca(this);
        this.f59654ph = C15626n.getScreenHeight(getContext());
        this.baO = true;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        boolean z;
        if (this.baN || (i3 | i4) != 0 || (i | i2) == 0) {
            z = false;
        } else {
            z = true;
            this.baN = true;
        }
        super.onSizeChanged(i, i2, i3, i4);
        if (z) {
            m69431qZ();
        }
    }

    /* JADX INFO: renamed from: qZ */
    private void m69431qZ() {
        if (this.baO) {
            m69426Po();
        }
    }

    /* JADX INFO: renamed from: Po */
    private void m69426Po() {
        if (m69427Pq()) {
            m69432Pp();
        } else {
            m69428Pr();
        }
    }

    /* JADX INFO: renamed from: Pp */
    public final void m69432Pp() {
        m69429Ps();
        InterfaceC15653l interfaceC15653l = this.f59653eW;
        if (interfaceC15653l != null) {
            interfaceC15653l.mo59322aZ();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Pq */
    public boolean m69427Pq() {
        if (!this.baQ.m71317Xh() || Math.abs(this.baQ.brw.height() - getHeight()) > getHeight() * (1.0f - this.baM) || getHeight() <= 0 || getWidth() <= 0) {
            return false;
        }
        Rect rect = this.baQ.brw;
        return rect.bottom > 0 && rect.top < this.f59654ph;
    }

    public void setCheckDefaultImpressionLogThreshold(float f) {
        this.baM = f;
    }

    /* JADX INFO: renamed from: Pr */
    private void m69428Pr() {
        if (this.baP == null) {
            this.baP = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.kwad.sdk.core.view.AdBasePvFrameLayout.1
                @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                public final void onScrollChanged() {
                    if (AdBasePvFrameLayout.this.m69427Pq()) {
                        AdBasePvFrameLayout.this.m69432Pp();
                    }
                }
            };
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            this.f59655qD = viewTreeObserver;
            if (viewTreeObserver != null) {
                viewTreeObserver.addOnScrollChangedListener(this.baP);
            }
        }
    }

    /* JADX INFO: renamed from: Ps */
    private void m69429Ps() {
        ViewTreeObserver viewTreeObserver;
        try {
            if (this.baP != null && (viewTreeObserver = this.f59655qD) != null && viewTreeObserver.isAlive()) {
                this.f59655qD.removeOnScrollChangedListener(this.baP);
            }
            this.baP = null;
        } catch (Exception e) {
            C14994c.printStackTrace(e);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m69429Ps();
        this.baN = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m69428Pr();
    }

    public void setVisibleListener(InterfaceC15653l interfaceC15653l) {
        this.f59653eW = interfaceC15653l;
    }
}
