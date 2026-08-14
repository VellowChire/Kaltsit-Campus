package com.smartdigimkt.p1310d2;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.widget.RelativeLayout;
import com.smartdigimkt.p1330g2.InterfaceC17953e;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View;

/* JADX INFO: renamed from: com.smartdigimkt.d2.e0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C17663e0 {

    /* JADX INFO: renamed from: a */
    public final Context f65492a;

    /* JADX INFO: renamed from: b */
    public final AbstractC18074c f65493b;

    /* JADX INFO: renamed from: c */
    public final C18016a f65494c;

    /* JADX INFO: renamed from: d */
    public final RelativeLayout f65495d;

    /* JADX INFO: renamed from: e */
    public final View f65496e;

    /* JADX INFO: renamed from: f */
    public final int f65497f;

    /* JADX INFO: renamed from: g */
    public final int f65498g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC17653b f65499h;

    /* JADX INFO: renamed from: i */
    public BaseG2CV2View f65500i;

    /* JADX INFO: renamed from: j */
    public long f65501j;

    /* JADX INFO: renamed from: k */
    public long f65502k;

    /* JADX INFO: renamed from: l */
    public final long f65503l;

    /* JADX INFO: renamed from: m */
    public final String f65504m;

    /* JADX INFO: renamed from: n */
    public final int f65505n;

    /* JADX INFO: renamed from: o */
    public final InterfaceC17953e f65506o;

    /* JADX INFO: renamed from: p */
    public final RunnableC17708z f65507p;

    /* JADX INFO: renamed from: q */
    public boolean f65508q = false;

    /* JADX INFO: renamed from: r */
    public final int f65509r;

    /* JADX INFO: renamed from: s */
    public long f65510s;

    /* JADX INFO: renamed from: t */
    public long f65511t;

    public C17663e0(Context context, AbstractC18074c abstractC18074c, C18016a c18016a, int i, C17660d0 c17660d0, RelativeLayout relativeLayout, View view, InterfaceC17953e interfaceC17953e, InterfaceC17653b interfaceC17653b) {
        this.f65492a = context;
        this.f65493b = abstractC18074c;
        this.f65494c = c18016a;
        this.f65495d = relativeLayout;
        this.f65496e = view;
        this.f65497f = i;
        this.f65506o = interfaceC17953e;
        this.f65499h = interfaceC17653b;
        this.f65498g = c17660d0.f65485b;
        this.f65503l = c17660d0.f65486c;
        this.f65502k = c17660d0.f65487d;
        this.f65504m = c17660d0.f65488e;
        this.f65505n = c17660d0.f65489f;
        this.f65509r = c17660d0.f65484a;
        this.f65507p = new RunnableC17708z(this, i);
    }

    /* JADX INFO: renamed from: a */
    public final void m76614a() {
        if (this.f65508q) {
            this.f65508q = false;
            long j = this.f65502k;
            if (j > 0) {
                this.f65502k = Math.max(j - (SystemClock.elapsedRealtime() - this.f65501j), 0L);
            }
            C19202e c19202eM78157a = C19202e.m78157a();
            c19202eM78157a.f70788b.removeCallbacks(this.f65507p);
            BaseG2CV2View baseG2CV2View = this.f65500i;
            if (baseG2CV2View != null) {
                baseG2CV2View.pauseAnimPlay();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final RelativeLayout.LayoutParams m76613a(int i) {
        if (i == 13) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            int i2 = this.f65497f;
            if (i2 == 3) {
                layoutParams.addRule(12);
                return layoutParams;
            }
            if (i2 == 2) {
                layoutParams.addRule(12);
                return layoutParams;
            }
            if (i2 != 1) {
                return layoutParams;
            }
            layoutParams.addRule(12);
            return layoutParams;
        }
        switch (i) {
            case 1:
                return new RelativeLayout.LayoutParams(-1, -1);
            case 2:
                return new RelativeLayout.LayoutParams(-1, -1);
            case 3:
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams2.addRule(13);
                return layoutParams2;
            case 4:
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
                if (this.f65497f != 2 && this.f65505n == 1) {
                    layoutParams3.setMargins(0, 0, 0, AbstractC19247k.m78321a(this.f65495d.getContext(), 290.0f));
                    layoutParams3.addRule(12);
                    return layoutParams3;
                }
                layoutParams3.addRule(13);
                return layoutParams3;
            case 5:
                if (this.f65497f == 2) {
                    RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, AbstractC19247k.m78321a(this.f65495d.getContext(), 48.0f));
                    layoutParams4.setMargins(AbstractC19247k.m78321a(this.f65495d.getContext(), 36.0f), 0, AbstractC19247k.m78321a(this.f65495d.getContext(), 36.0f), 0);
                    layoutParams4.addRule(13);
                    return layoutParams4;
                }
                RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(AbstractC19247k.m78321a(this.f65495d.getContext(), 300.0f), AbstractC19247k.m78321a(this.f65495d.getContext(), 48.0f));
                if (this.f65505n == 2) {
                    layoutParams5.setMargins(0, 0, AbstractC19247k.m78321a(this.f65495d.getContext(), 24.0f), AbstractC19247k.m78321a(this.f65495d.getContext(), 96.0f));
                    layoutParams5.addRule(11);
                    layoutParams5.addRule(12);
                    return layoutParams5;
                }
                layoutParams5.setMargins(0, 0, 0, AbstractC19247k.m78321a(this.f65495d.getContext(), 290.0f));
                layoutParams5.addRule(14);
                layoutParams5.addRule(12);
                return layoutParams5;
            case 6:
                return new RelativeLayout.LayoutParams(-1, -1);
            case 7:
                return new RelativeLayout.LayoutParams(-1, -1);
            case 8:
            case 9:
            case 10:
                return new RelativeLayout.LayoutParams(-1, -1);
            default:
                return new RelativeLayout.LayoutParams(-2, -2);
        }
    }
}
