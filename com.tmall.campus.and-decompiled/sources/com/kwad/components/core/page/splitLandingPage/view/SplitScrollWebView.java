package com.kwad.components.core.page.splitLandingPage.view;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.kwad.components.core.p1037t.C13961d;
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.p1084c.p1085a.C14445a;

/* JADX INFO: loaded from: classes5.dex */
public class SplitScrollWebView extends KsAdWebView {
    private boolean afO;
    private InterfaceC13883a afP;
    private float afQ;
    private boolean afR;
    private int afq;

    /* JADX INFO: renamed from: com.kwad.components.core.page.splitLandingPage.view.SplitScrollWebView$a */
    public interface InterfaceC13883a {
        /* JADX INFO: renamed from: g */
        void mo64350g(float f);

        /* JADX INFO: renamed from: uR */
        boolean mo64351uR();
    }

    public SplitScrollWebView(Context context) {
        super(context);
        this.afO = false;
        m64352uL();
    }

    public SplitScrollWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.afO = false;
        m64352uL();
    }

    public SplitScrollWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.afO = false;
        m64352uL();
    }

    public void setDisableAnimation(boolean z) {
        this.afO = z;
    }

    public void setSplitScrollWebViewListener(InterfaceC13883a interfaceC13883a) {
        this.afP = interfaceC13883a;
    }

    /* JADX INFO: renamed from: uL */
    private void m64352uL() {
        this.afq = 0;
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int screenHeight;
        if (this.afq != 0) {
            int statusBarHeight = C13961d.m64693wJ() ? C14445a.getStatusBarHeight(getContext()) : 0;
            if (getContext() instanceof Activity) {
                screenHeight = C14445a.m66662k((Activity) getContext());
            } else {
                screenHeight = C14445a.getScreenHeight(getContext());
            }
            i2 = View.MeasureSpec.makeMeasureSpec((screenHeight - statusBarHeight) - this.afq, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    @Override // com.kwad.sdk.core.webview.KsAdWebView, android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        if (this.afO) {
            return super.onTouchEvent(motionEventObtain);
        }
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        float y = motionEvent.getY();
        if (actionMasked == 0) {
            this.afQ = y;
            this.afR = false;
            return super.onTouchEvent(motionEvent);
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                float f = this.afQ;
                float f2 = f - y;
                InterfaceC13883a interfaceC13883a = this.afP;
                if (interfaceC13883a != null && y <= f) {
                    this.afR = true;
                    interfaceC13883a.mo64350g(f2);
                }
                return super.onTouchEvent(motionEventObtain);
            }
            if (actionMasked != 3) {
                return false;
            }
        }
        InterfaceC13883a interfaceC13883a2 = this.afP;
        if (interfaceC13883a2 == null) {
            return false;
        }
        if ((this.afQ - y < 0.0f && !this.afR) || !interfaceC13883a2.mo64351uR()) {
            return false;
        }
        this.afO = true;
        return false;
    }
}
