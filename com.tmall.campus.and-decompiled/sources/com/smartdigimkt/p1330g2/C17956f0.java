package com.smartdigimkt.p1330g2;

import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.TwistG2CV2View;
import java.util.HashMap;

/* JADX INFO: renamed from: com.smartdigimkt.g2.f0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C17956f0 extends AbstractC17955f {

    /* JADX INFO: renamed from: i */
    public TwistG2CV2View f66471i;

    /* JADX INFO: renamed from: j */
    public final RunnableC17952d0 f66472j = new RunnableC17952d0(this);

    @Override // com.smartdigimkt.p1330g2.AbstractC17955f
    /* JADX INFO: renamed from: a */
    public final void mo76936a(int i, HashMap map) {
        try {
            if (i != 112) {
                if (i == 114) {
                    m76940a();
                    return;
                } else if (i != 115) {
                    return;
                }
            }
            TwistG2CV2View twistG2CV2View = this.f66471i;
            if (twistG2CV2View != null) {
                twistG2CV2View.removeCallbacks(this.f66472j);
            }
            try {
                TwistG2CV2View twistG2CV2View2 = this.f66471i;
                if (twistG2CV2View2 != null && twistG2CV2View2.getParent() != null) {
                    ((ViewGroup) this.f66471i.getParent()).removeView(this.f66471i);
                }
            } catch (Throwable unused) {
            }
            TwistG2CV2View twistG2CV2View3 = this.f66471i;
            if (twistG2CV2View3 != null) {
                twistG2CV2View3.release();
                this.f66471i = null;
            }
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76940a() {
        try {
            int i = this.f66467e;
            if (i != 1 && i != 2 && i != 3) {
                return;
            }
            if (this.f66463a == null || this.f66464b == null || this.f66465c.f66605r == null) {
                return;
            }
            if (this.f66471i == null) {
                TwistG2CV2View twistG2CV2View = new TwistG2CV2View(this.f66463a);
                this.f66471i = twistG2CV2View;
                twistG2CV2View.initView(this.f66467e, 0);
            }
            AbstractC18075d abstractC18075d = this.f66465c.f66605r;
            this.f66471i.setTwistConfig(abstractC18075d.f66860V1, abstractC18075d.f66863W1, abstractC18075d.f66866X1, new C17954e0(this));
            ViewGroup viewGroup = this.f66466d;
            if (viewGroup == null) {
                return;
            }
            if (this.f66468f != null) {
                this.f66468f.addView(this.f66471i, new RelativeLayout.LayoutParams(-1, -1));
            } else {
                viewGroup.addView(this.f66471i, new ViewGroup.LayoutParams(-1, -1));
            }
            this.f66471i.removeCallbacks(this.f66472j);
            this.f66471i.post(this.f66472j);
        } catch (Throwable unused) {
        }
    }
}
