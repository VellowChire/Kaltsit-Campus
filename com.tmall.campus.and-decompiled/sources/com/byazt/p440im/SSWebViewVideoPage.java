package com.byazt.p440im;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.widget.ScrollView;
import com.byazt.lrx.SSWebView;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 148, 1593})
public class SSWebViewVideoPage extends SSWebView {

    /* JADX INFO: renamed from: i */
    public boolean f36836i;

    /* JADX INFO: renamed from: mj */
    public boolean f36837mj;

    /* JADX INFO: renamed from: w */
    public float f36838w;

    /* JADX INFO: renamed from: y */
    public ViewParent f36839y;

    public SSWebViewVideoPage(Context context) {
        super(context);
        this.f36836i = true;
        this.f36838w = -1.0f;
        this.f36837mj = false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f36839y == null) {
            this.f36839y = m41255vf((View) this);
        }
        if (motionEvent.getAction() == 0) {
            this.f36838w = motionEvent.getY();
        } else if (motionEvent.getAction() == 2) {
            float y = motionEvent.getY() - this.f36838w;
            if (y > 0.0f) {
                m38325vf(true);
            } else if (y != 0.0f && y < 0.0f) {
                m38325vf(false);
            }
            this.f36838w = motionEvent.getY();
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            m38326w();
            this.f36837mj = false;
        }
        return super.onTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: vf */
    public void m38325vf(boolean z) {
        if (((ScrollView) this.f36839y).getScrollY() == 0) {
            if (z) {
                m38326w();
                return;
            } else {
                m38324mj();
                return;
            }
        }
        if (!this.f36836i) {
            m38326w();
        } else if (z) {
            m38324mj();
        } else {
            m38326w();
        }
    }

    /* JADX INFO: renamed from: w */
    public void m38326w() {
        if (this.f36837mj) {
            return;
        }
        this.f36839y.requestDisallowInterceptTouchEvent(true);
        this.f36837mj = true;
    }

    /* JADX INFO: renamed from: mj */
    public void m38324mj() {
        if (this.f36837mj) {
            return;
        }
        this.f36839y.requestDisallowInterceptTouchEvent(false);
        this.f36837mj = true;
    }

    @Override // android.view.View
    public void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        super.onOverScrolled(i, i2, z, z2);
        if (i2 == 0 && z2) {
            this.f36836i = true;
        } else {
            this.f36836i = false;
        }
    }
}
