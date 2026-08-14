package com.anythink.core.common.p202v;

import android.text.TextUtils;
import com.anythink.core.api.ATAdMixBidInfo;
import com.anythink.core.api.ATSDK;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.bridge.p108a.C4490a;
import com.anythink.core.common.C4520a;
import com.anythink.core.common.p117d.C4561k;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.AbstractC4651bw;
import com.anythink.core.common.p121h.C4605ad;
import com.anythink.core.common.p121h.C4625ax;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4655c;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p191u.C5148b;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.p109c.p113d.C4515c;
import com.anythink.core.p215e.C5263b;
import com.anythink.core.p215e.C5265d;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.common.v.c */
/* JADX INFO: loaded from: classes2.dex */
public class C5189c {

    /* JADX INFO: renamed from: a */
    private static final String f17637a = "anythink_event_listener";

    /* JADX INFO: renamed from: b */
    private static volatile C5189c f17638b;

    /* JADX INFO: renamed from: c */
    private final C5148b f17639c = new C5148b();

    /* JADX INFO: renamed from: a */
    public static C5189c m14421a() {
        if (f17638b == null) {
            synchronized (C5189c.class) {
                try {
                    if (f17638b == null) {
                        f17638b = new C5189c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f17638b;
    }

    private C5189c() {
    }

    /* JADX INFO: renamed from: b */
    public final C5148b m14427b() {
        return this.f17639c;
    }

    /* JADX INFO: renamed from: a */
    public static void m14423a(C4655c c4655c) {
        if (c4655c != null) {
            try {
                ATBaseAdAdapter aTBaseAdAdapterM9859e = c4655c.m9859e();
                if (aTBaseAdAdapterM9859e != null) {
                    C4490a.m7531a();
                    C4490a.m7532a(aTBaseAdAdapterM9859e, C4490a.f10548a, aTBaseAdAdapterM9859e.getTrackingInfo().m9534aQ());
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m14424a(ATBaseAdAdapter aTBaseAdAdapter) {
        if (aTBaseAdAdapter != null) {
            m14425a(aTBaseAdAdapter, aTBaseAdAdapter.getTrackingInfo(), true);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m14425a(ATBaseAdAdapter aTBaseAdAdapter, C4672n c4672n, boolean z) {
        this.f17639c.m13998a((AbstractC4651bw) c4672n);
        if (aTBaseAdAdapter != null && z) {
            m14422a(c4672n, aTBaseAdAdapter.getUnitGroupInfo(), aTBaseAdAdapter, 0);
        }
        try {
            if (ATSDK.isCnSDK()) {
                C4490a.m7531a();
                C4490a.m7532a(aTBaseAdAdapter, C4490a.f10549b, c4672n.m9534aQ());
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m14428b(ATBaseAdAdapter aTBaseAdAdapter) {
        if (aTBaseAdAdapter != null) {
            m14429b(aTBaseAdAdapter, aTBaseAdAdapter.getTrackingInfo(), true);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m14429b(ATBaseAdAdapter aTBaseAdAdapter, C4672n c4672n, boolean z) {
        this.f17639c.m14002e(c4672n);
        if (aTBaseAdAdapter != null && z) {
            m14422a(c4672n, aTBaseAdAdapter.getUnitGroupInfo(), aTBaseAdAdapter, 1);
        }
        try {
            if (ATSDK.isCnSDK()) {
                C4490a.m7531a();
                C4490a.m7532a(aTBaseAdAdapter, C4490a.f10550c, c4672n.m9534aQ());
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m14426a(C4672n c4672n) {
        this.f17639c.m14000c(c4672n);
    }

    /* JADX INFO: renamed from: c */
    public final void m14430c(ATBaseAdAdapter aTBaseAdAdapter) {
        if (aTBaseAdAdapter != null) {
            m14426a(aTBaseAdAdapter.getTrackingInfo());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m14422a(final AbstractC4651bw abstractC4651bw, C4652bx c4652bx, final ATBaseAdAdapter aTBaseAdAdapter, final int i) {
        if (abstractC4651bw == null || c4652bx == null || c4652bx.m9795n() == 8) {
            return;
        }
        C5185d.m14395a().m14405a(new Runnable() { // from class: com.anythink.core.common.v.c.1
            @Override // java.lang.Runnable
            public final void run() {
                ATAdMixBidInfo.XBiddingInfo xBiddingInfo;
                ATAdMixBidInfo.BidEntity biddingInfo;
                C4605ad c4605adM9612Y;
                try {
                    C5263b c5263bM15374b = C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p());
                    if (c5263bM15374b == null || c5263bM15374b.m15257c() == null || !c5263bM15374b.m15257c().contains(28) || (xBiddingInfo = ATAdMixBidInfo.getInstance().getXBiddingInfo()) == null || (biddingInfo = xBiddingInfo.getBiddingInfo(C4561k.m8130a(aTBaseAdAdapter))) == null) {
                        return;
                    }
                    String adTittle = biddingInfo.getAdTittle();
                    String adUserName = biddingInfo.getAdUserName();
                    if (TextUtils.isEmpty(adTittle) && TextUtils.isEmpty(adUserName)) {
                        return;
                    }
                    List<C4655c> listM7796a = C4520a.m7776a().m7796a(abstractC4651bw.m9532aO());
                    if (listM7796a != null) {
                        for (C4655c c4655c : listM7796a) {
                            if (c4655c != null && c4655c.m9856c() == 0) {
                                C4672n c4672nM9863i = c4655c.m9863i();
                                C4652bx unitGroupInfo = c4655c.m9859e().getUnitGroupInfo();
                                if (unitGroupInfo != null && unitGroupInfo.m9795n() == 28 && unitGroupInfo.m9827w() && (c4605adM9612Y = unitGroupInfo.m9612Y()) != null) {
                                    C4625ax c4625ax = new C4625ax(8, unitGroupInfo, c4672nM9863i, C5201o.m14603a(unitGroupInfo));
                                    c4625ax.m9132a(biddingInfo);
                                    c4625ax.m9131a(i);
                                    C4515c.m7690a(c4605adM9612Y, c4625ax, true, 32);
                                }
                            }
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }, 2);
    }
}
