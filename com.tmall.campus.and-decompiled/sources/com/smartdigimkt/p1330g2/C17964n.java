package com.smartdigimkt.p1330g2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1396r1.C18702q2;
import com.smartdigimkt.p1411t3.C18966d;
import com.smartdigimkt.p1423v3.AbstractC19107d;
import com.smartdigimkt.p1439y1.C19221d;
import com.smartdigimkt.sdk.basead.p1406ui.improveclick.incentivetask.BaseIncentiveTaskView;
import java.util.HashMap;

/* JADX INFO: renamed from: com.smartdigimkt.g2.n */
/* JADX INFO: loaded from: classes6.dex */
public final class C17964n extends AbstractC17955f {

    /* JADX INFO: renamed from: i */
    public C18966d f66484i;

    /* JADX INFO: renamed from: j */
    public BaseIncentiveTaskView f66485j;

    /* JADX INFO: renamed from: k */
    public long f66486k;

    /* JADX INFO: renamed from: l */
    public long f66487l;

    /* JADX INFO: renamed from: m */
    public boolean f66488m;

    /* JADX INFO: renamed from: n */
    public int f66489n;

    /* JADX INFO: renamed from: o */
    public int f66490o = 3;

    @Override // com.smartdigimkt.p1330g2.AbstractC17955f
    /* JADX INFO: renamed from: a */
    public final void mo76937a(Context context, AbstractC18074c abstractC18074c, C18016a c18016a, ViewGroup viewGroup, RelativeLayout relativeLayout, View view, int i, InterfaceC17953e interfaceC17953e) {
        super.mo76937a(context, abstractC18074c, c18016a, viewGroup, relativeLayout, view, i, interfaceC17953e);
    }

    @Override // com.smartdigimkt.p1330g2.AbstractC17955f
    /* JADX INFO: renamed from: a */
    public final void mo76936a(int i, HashMap map) {
        C19221d c19221d;
        if (i != 107 && i != 108) {
            if (i == 114) {
                if (this.f66484i == null) {
                    this.f66484i = new C18966d(this.f66465c.f66605r.f66900j1, new RunnableC17962l(this));
                }
                Object obj = map.get("video_length");
                if (obj != null && (obj instanceof Long)) {
                    this.f66486k = ((Long) obj).longValue();
                }
                C18966d c18966d = this.f66484i;
                if (c18966d != null) {
                    c18966d.m77884b();
                    return;
                }
                return;
            }
            if (i != 120) {
                switch (i) {
                    case 110:
                        C18966d c18966d2 = this.f66484i;
                        if (c18966d2 != null) {
                            c18966d2.m77884b();
                        }
                        BaseIncentiveTaskView baseIncentiveTaskView = this.f66485j;
                        if (baseIncentiveTaskView != null) {
                            baseIncentiveTaskView.onResume();
                        }
                        break;
                    case 111:
                        C18966d c18966d3 = this.f66484i;
                        if (c18966d3 != null) {
                            c18966d3.m77883a();
                        }
                        BaseIncentiveTaskView baseIncentiveTaskView2 = this.f66485j;
                        if (baseIncentiveTaskView2 != null) {
                            baseIncentiveTaskView2.onPause();
                        }
                        break;
                }
            }
        }
        C18966d c18966d4 = this.f66484i;
        if (c18966d4 != null) {
            c18966d4.m77885c();
            this.f66484i = null;
        }
        BaseIncentiveTaskView baseIncentiveTaskView3 = this.f66485j;
        if (baseIncentiveTaskView3 != null) {
            AbstractC19107d.m78052a(baseIncentiveTaskView3);
            InterfaceC17953e interfaceC17953e = this.f66470h;
            if ((interfaceC17953e instanceof C18702q2) && (c19221d = ((C18702q2) interfaceC17953e).f68684a.f69050n) != null) {
                c19221d.f70829r = true;
                c19221d.m78205c();
            }
            this.f66485j.release();
            this.f66485j = null;
        }
    }
}
