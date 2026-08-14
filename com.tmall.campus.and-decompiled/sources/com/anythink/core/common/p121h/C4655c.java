package com.anythink.core.common.p121h;

import android.os.Looper;
import android.util.Log;
import com.anythink.core.api.ATAdInfo;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.common.p117d.C4561k;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p202v.C5197k;
import com.anythink.core.common.p202v.C5201o;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.anythink.core.common.h.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4655c implements Comparable<C4655c> {

    /* JADX INFO: renamed from: b */
    private int f13121b;

    /* JADX INFO: renamed from: c */
    private long f13122c;

    /* JADX INFO: renamed from: d */
    private ATBaseAdAdapter f13123d;

    /* JADX INFO: renamed from: e */
    private BaseAd f13124e;

    /* JADX INFO: renamed from: f */
    private int f13125f;

    /* JADX INFO: renamed from: g */
    private long f13126g;

    /* JADX INFO: renamed from: h */
    private int f13127h;

    /* JADX INFO: renamed from: i */
    private long f13128i;

    /* JADX INFO: renamed from: j */
    private boolean f13129j;

    /* JADX INFO: renamed from: l */
    private boolean f13131l;

    /* JADX INFO: renamed from: a */
    private String f13120a = getClass().getSimpleName();

    /* JADX INFO: renamed from: k */
    private String f13130k = "1";

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(C4655c c4655c) {
        C4655c c4655c2 = c4655c;
        C4652bx unitGroupInfo = this.f13123d.getUnitGroupInfo();
        C4652bx unitGroupInfo2 = c4655c2.f13123d.getUnitGroupInfo();
        int iM14481b = C5197k.m14481b(unitGroupInfo, unitGroupInfo2);
        if (iM14481b < 0) {
            return -1;
        }
        if (iM14481b > 0) {
            return 1;
        }
        int i = unitGroupInfo.f13098m;
        int i2 = unitGroupInfo2.f13098m;
        if (i < i2) {
            return -1;
        }
        if (i != i2) {
            return 1;
        }
        if (m9854b() < c4655c2.m9854b()) {
            return -1;
        }
        return m9854b() != c4655c2.m9854b() ? 1 : 0;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m9853a() {
        return this.f13127h == 1 && System.currentTimeMillis() - this.f13122c < this.f13128i;
    }

    /* JADX INFO: renamed from: b */
    public final long m9854b() {
        return this.f13122c + this.f13128i;
    }

    /* JADX INFO: renamed from: a */
    public final void m9849a(long j) {
        this.f13128i = j;
    }

    /* JADX INFO: renamed from: r */
    private long m9847r() {
        return this.f13126g;
    }

    /* JADX INFO: renamed from: b */
    public final void m9855b(long j) {
        this.f13126g = j;
    }

    /* JADX INFO: renamed from: c */
    public final int m9856c() {
        return this.f13125f;
    }

    /* JADX INFO: renamed from: a */
    public final void m9848a(int i) {
        C4652bx unitGroupInfo;
        C4605ad c4605adM9612Y;
        this.f13125f = i;
        if (i > 0) {
            this.f13127h = 0;
            ATBaseAdAdapter aTBaseAdAdapter = this.f13123d;
            if (aTBaseAdAdapter == null || (unitGroupInfo = aTBaseAdAdapter.getUnitGroupInfo()) == null || (c4605adM9612Y = unitGroupInfo.m9612Y()) == null) {
                return;
            }
            c4605adM9612Y.m8875p();
        }
    }

    /* JADX INFO: renamed from: d */
    public final long m9858d() {
        return this.f13122c;
    }

    /* JADX INFO: renamed from: c */
    public final void m9857c(long j) {
        this.f13127h = 1;
        this.f13122c = j;
    }

    /* JADX INFO: renamed from: e */
    public final ATBaseAdAdapter m9859e() {
        return this.f13123d;
    }

    /* JADX INFO: renamed from: a */
    public final void m9851a(ATBaseAdAdapter aTBaseAdAdapter) {
        this.f13123d = aTBaseAdAdapter;
    }

    /* JADX INFO: renamed from: f */
    public final BaseAd m9860f() {
        return this.f13124e;
    }

    /* JADX INFO: renamed from: a */
    public final void m9850a(BaseAd baseAd) {
        this.f13124e = baseAd;
        ATBaseAdAdapter aTBaseAdAdapter = this.f13123d;
        if ((!(aTBaseAdAdapter != null) || !(aTBaseAdAdapter.getUnitGroupInfo() != null)) || this.f13123d.getUnitGroupInfo().m9718bf() != null) {
            return;
        }
        this.f13123d.getUnitGroupInfo().m9622a(baseAd);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m9861g() {
        BaseAd baseAd;
        C4652bx unitGroupInfo;
        C4605ad c4605adM9612Y;
        try {
        } catch (Exception e) {
            Log.e("AdCacheInfo", "isNetworkAdReady()  >>> " + e.getMessage());
        }
        if (this.f13129j || this.f13125f > 0) {
            return false;
        }
        ATBaseAdAdapter aTBaseAdAdapter = this.f13123d;
        if (aTBaseAdAdapter != null && (unitGroupInfo = aTBaseAdAdapter.getUnitGroupInfo()) != null && (c4605adM9612Y = unitGroupInfo.m9612Y()) != null && c4605adM9612Y.m8884y()) {
            this.f13131l = true;
            return false;
        }
        if (this.f13123d != null && (baseAd = this.f13124e) != null && baseAd.isValid()) {
            return true;
        }
        try {
            if (Looper.myLooper() == null) {
                Looper.prepare();
            }
        } catch (Throwable unused) {
        }
        ATBaseAdAdapter aTBaseAdAdapter2 = this.f13123d;
        if (aTBaseAdAdapter2 != null) {
            return aTBaseAdAdapter2.internalIsAdReady();
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m9862h() {
        return this.f13129j;
    }

    /* JADX INFO: renamed from: i */
    public final C4672n m9863i() {
        BaseAd baseAd = this.f13124e;
        return baseAd != null ? baseAd.getDetail() : this.f13123d.getTrackingInfo();
    }

    /* JADX INFO: renamed from: j */
    public final boolean m9864j() {
        return this.f13122c + this.f13126g > System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: k */
    public final boolean m9865k() {
        return m9864j() && m9861g();
    }

    /* JADX INFO: renamed from: a */
    public final void m9852a(String str) {
        this.f13130k = str;
    }

    /* JADX INFO: renamed from: l */
    public final String m9866l() {
        return this.f13130k;
    }

    /* JADX INFO: renamed from: m */
    public final synchronized void m9867m() {
        if (this.f13129j) {
            return;
        }
        this.f13129j = true;
        if (this.f13125f <= 0) {
            C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.core.common.h.c.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        if (C4655c.this.f13125f <= 0) {
                            if (C4655c.this.f13123d != null) {
                                C4655c.this.f13123d.internalDestroy();
                            }
                            if (C4655c.this.f13124e != null) {
                                C4655c.this.f13124e.destroy();
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: n */
    public final double m9868n() {
        return C5201o.m14603a(this.f13123d.getUnitGroupInfo());
    }

    /* JADX INFO: renamed from: o */
    public final C4652bx m9869o() {
        return this.f13123d.getUnitGroupInfo();
    }

    /* JADX INFO: renamed from: q */
    public final boolean m9871q() {
        return this.f13131l;
    }

    public String toString() {
        return "AdCacheInfo{UnitGroupInfo:" + this.f13123d.getUnitGroupInfo().toString() + ", showTime=" + this.f13125f + ", cacheTime=" + this.f13126g + ", upStatus=" + this.f13127h + ", upStatusOutDateTime=" + (this.f13122c + this.f13128i) + ", hasDestroy=" + this.f13129j + DinamicTokenizer.TokenRBR;
    }

    /* JADX INFO: renamed from: d */
    private int m9846d(C4655c c4655c) {
        C4652bx unitGroupInfo = this.f13123d.getUnitGroupInfo();
        C4652bx unitGroupInfo2 = c4655c.f13123d.getUnitGroupInfo();
        int iM14481b = C5197k.m14481b(unitGroupInfo, unitGroupInfo2);
        if (iM14481b < 0) {
            return -1;
        }
        if (iM14481b > 0) {
            return 1;
        }
        int i = unitGroupInfo.f13098m;
        int i2 = unitGroupInfo2.f13098m;
        if (i < i2) {
            return -1;
        }
        if (i != i2) {
            return 1;
        }
        if (m9854b() < c4655c.m9854b()) {
            return -1;
        }
        return m9854b() != c4655c.m9854b() ? 1 : 0;
    }

    /* JADX INFO: renamed from: p */
    public final ATAdInfo m9870p() {
        BaseAd baseAd = this.f13124e;
        ATBaseAdAdapter aTBaseAdAdapter = this.f13123d;
        if (baseAd != null) {
            return C4561k.m8129a(baseAd, aTBaseAdAdapter, 4);
        }
        if (aTBaseAdAdapter != null) {
            return C4561k.m8131a(aTBaseAdAdapter, 4);
        }
        return null;
    }
}
