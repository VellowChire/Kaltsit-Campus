package com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.smartdigimkt.p1310d2.C17656c;
import com.smartdigimkt.p1310d2.InterfaceC17653b;
import com.smartdigimkt.p1330g2.InterfaceC17953e;
import com.smartdigimkt.p1396r1.C18702q2;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1439y1.C19221d;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseLifecycleG2CV2View extends BaseG2CV2View {

    /* JADX INFO: renamed from: h */
    public GTCV2InnerCountDownView f69660h;

    public BaseLifecycleG2CV2View(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: b */
    public final void m77822b() {
        if (this.f69660h == null) {
            this.f69660h = new GTCV2InnerCountDownView(getContext());
            addView(this.f69660h, new ViewGroup.MarginLayoutParams(-1, -1));
            this.f69660h.initSetting(new C17656c(this));
        }
        C19202e c19202eM78157a = C19202e.m78157a();
        c19202eM78157a.f70788b.removeCallbacks(this.f69656d);
    }

    public abstract int getClickArea();

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public void init(long j, int i, int i2, InterfaceC17953e interfaceC17953e, InterfaceC17653b interfaceC17653b) {
        C19221d c19221d;
        super.init(j, i, i2, interfaceC17953e, interfaceC17653b);
        InterfaceC17953e interfaceC17953e2 = this.f69657e;
        if (!(interfaceC17953e2 instanceof C18702q2) || (c19221d = ((C18702q2) interfaceC17953e2).f68684a.f69050n) == null) {
            return;
        }
        c19221d.f70829r = false;
        c19221d.m78202b();
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public void pauseAnim() {
        GTCV2InnerCountDownView gTCV2InnerCountDownView = this.f69660h;
        if (gTCV2InnerCountDownView != null) {
            gTCV2InnerCountDownView.onPause();
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public void pauseAnimPlay() {
        GTCV2InnerCountDownView gTCV2InnerCountDownView = this.f69660h;
        if (gTCV2InnerCountDownView != null) {
            gTCV2InnerCountDownView.onPause();
        } else {
            super.pauseAnimPlay();
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public void release() {
        C19221d c19221d;
        super.release();
        GTCV2InnerCountDownView gTCV2InnerCountDownView = this.f69660h;
        if (gTCV2InnerCountDownView != null) {
            gTCV2InnerCountDownView.release();
        }
        InterfaceC17953e interfaceC17953e = this.f69657e;
        if (!(interfaceC17953e instanceof C18702q2) || (c19221d = ((C18702q2) interfaceC17953e).f68684a.f69050n) == null) {
            return;
        }
        c19221d.f70829r = true;
        c19221d.m78205c();
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public void resumeAnim() {
        GTCV2InnerCountDownView gTCV2InnerCountDownView = this.f69660h;
        if (gTCV2InnerCountDownView != null) {
            gTCV2InnerCountDownView.onResume();
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public void resumeAnimPlay() {
        GTCV2InnerCountDownView gTCV2InnerCountDownView = this.f69660h;
        if (gTCV2InnerCountDownView != null) {
            gTCV2InnerCountDownView.onResume();
        } else {
            super.resumeAnimPlay();
        }
    }

    public BaseLifecycleG2CV2View(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public BaseLifecycleG2CV2View(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
