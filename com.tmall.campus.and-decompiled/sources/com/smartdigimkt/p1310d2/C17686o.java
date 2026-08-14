package com.smartdigimkt.p1310d2;

import android.content.Context;
import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import com.anythink.core.common.p114a.C4522b;
import com.smartdigimkt.p1330g2.InterfaceC17953e;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1367m3.C18240c;
import com.smartdigimkt.p1383p1.C18444d;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1423v3.AbstractC19107d;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.d2.o */
/* JADX INFO: loaded from: classes6.dex */
public final class C17686o {

    /* JADX INFO: renamed from: a */
    public final Context f65529a;

    /* JADX INFO: renamed from: b */
    public final AbstractC18074c f65530b;

    /* JADX INFO: renamed from: c */
    public final C18016a f65531c;

    /* JADX INFO: renamed from: d */
    public final RelativeLayout f65532d;

    /* JADX INFO: renamed from: e */
    public final int f65533e;

    /* JADX INFO: renamed from: f */
    public final View f65534f;

    /* JADX INFO: renamed from: h */
    public C17663e0 f65536h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC17953e f65537i;

    /* JADX INFO: renamed from: j */
    public Map f65538j;

    /* JADX INFO: renamed from: k */
    public final C17684n f65539k = new C17684n(this);

    /* JADX INFO: renamed from: g */
    public final ConcurrentLinkedQueue f65535g = new ConcurrentLinkedQueue();

    /* JADX WARN: Removed duplicated region for block: B:15:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C17686o(Context context, AbstractC18074c abstractC18074c, C18016a c18016a, int i, RelativeLayout relativeLayout, View view, InterfaceC17953e interfaceC17953e) {
        AbstractC18075d abstractC18075d;
        this.f65529a = context;
        this.f65530b = abstractC18074c;
        this.f65531c = c18016a;
        this.f65533e = i;
        this.f65532d = relativeLayout;
        this.f65534f = view;
        this.f65537i = interfaceC17953e;
        AbstractC18075d abstractC18075d2 = c18016a.f66605r;
        int iM78310y = i == 3 ? abstractC18075d2.f66907m : AbstractC19244h.m78310y(context);
        long j = abstractC18075d2.f66923r0;
        String str = abstractC18075d2.f66926s0;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() > 0) {
                int i2 = 0;
                while (i2 < jSONArray.length()) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i2);
                    int iOptInt = jSONObjectOptJSONObject.optInt("cgf_type", -1);
                    if (m76617a(iOptInt, iM78310y)) {
                        abstractC18075d = abstractC18075d2;
                    } else {
                        long jOptLong = jSONObjectOptJSONObject.optLong("cgf_st", -1L);
                        if (iOptInt > 0 && jOptLong >= 0) {
                            abstractC18075d = abstractC18075d2;
                            this.f65535g.add(new C17663e0(this.f65529a, this.f65530b, this.f65531c, this.f65533e, new C17660d0(i2 + 1, iOptInt, j, jOptLong, abstractC18075d2.f66929t0, iM78310y), this.f65532d, this.f65534f, this.f65537i, this.f65539k));
                        }
                    }
                    i2++;
                    abstractC18075d2 = abstractC18075d;
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76616a() {
        C17663e0 c17663e0 = this.f65536h;
        if (c17663e0 != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = c17663e0.f65510s;
            c17663e0.f65511t = jCurrentTimeMillis - j;
            if (j > 0) {
                C18016a c18016a = c17663e0.f65494c;
                AbstractC18074c abstractC18074c = c17663e0.f65493b;
                boolean zM77995e = AbstractC19080z.m77995e(abstractC18074c, c18016a);
                int i = c17663e0.f65509r;
                int i2 = c17663e0.f65498g;
                long j2 = c17663e0.f65510s;
                long j3 = c17663e0.f65511t;
                if (c18016a != null && abstractC18074c != null) {
                    C18240c c18240c = new C18240c(null, null);
                    c18240c.f67763a = "1004699";
                    c18240c.m77297a(c18016a);
                    c18240c.f67774l = zM77995e ? "2" : "1";
                    c18240c.f67775m = String.valueOf(i);
                    c18240c.f67776n = String.valueOf(j2);
                    c18240c.f67777o = String.valueOf(j3);
                    c18240c.f67778p = String.valueOf(c18016a.f66589b);
                    c18240c.f67779q = String.valueOf(i2);
                    if (abstractC18074c instanceof C18073b) {
                        C18073b c18073b = (C18073b) abstractC18074c;
                        c18240c.f67780r = String.valueOf(c18073b.f67010o0);
                        c18240c.f67781s = String.valueOf(c18073b.f66765a);
                    }
                    AbstractC19029h.m77931a(c18240c);
                }
            }
            C19202e.m78157a().f70788b.removeCallbacks(c17663e0.f65507p);
            BaseG2CV2View baseG2CV2View = c17663e0.f65500i;
            if (baseG2CV2View != null) {
                baseG2CV2View.release();
                AbstractC19107d.m78052a(c17663e0.f65500i);
            }
            View view = c17663e0.f65496e;
            if (view != null) {
                view.setBackgroundColor(Color.parseColor("#80000000"));
                c17663e0.f65496e.setVisibility(8);
            }
            this.f65536h = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m76618b() {
        C17663e0 c17663e0 = this.f65536h;
        if (c17663e0 == null) {
            m76619c();
            return;
        }
        if (c17663e0.f65508q) {
            return;
        }
        c17663e0.f65508q = true;
        c17663e0.f65501j = SystemClock.elapsedRealtime();
        C19202e.m78157a().m78160a(c17663e0.f65502k, c17663e0.f65507p);
    }

    /* JADX INFO: renamed from: c */
    public final void m76619c() {
        m76616a();
        if (this.f65535g.size() > 0) {
            this.f65536h = (C17663e0) this.f65535g.poll();
            m76618b();
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m76617a(int i, int i2) {
        boolean z;
        switch (i) {
            case 1:
            case 6:
            case 7:
            case 11:
            case 12:
                if (i == 6 && !C18444d.m77410a().m77416c(C4522b.d.f10995i)) {
                    break;
                }
                break;
            case 2:
                if (!AbstractC19080z.m77995e(this.f65530b, this.f65531c)) {
                    int i3 = this.f65533e;
                    if (i3 != 1 && i3 != 3) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 3:
                int i4 = this.f65533e;
                if (i4 != 1 && i4 != 3) {
                    break;
                }
                break;
            case 4:
            case 5:
                int i5 = this.f65533e;
                if ((i5 == 1 || i5 == 2 || i5 == 3) && this.f65534f != null) {
                }
                break;
            case 8:
            case 9:
            case 10:
                z = (this.f65531c.f66589b == 1 && i2 == 1) ? false : true;
                if (!z) {
                    if (i == 9 && !C18444d.m77410a().m77416c(C4522b.d.f10992f)) {
                        z = true;
                    }
                    if ((i == 8 || i == 10) && !C18444d.m77410a().m77416c(C4522b.d.f10997k)) {
                        z = true;
                    }
                    if (i == 10 && !C18444d.m77410a().m77416c(C4522b.d.f10998l)) {
                        z = true;
                    }
                    if (i == 8 && !C18444d.m77410a().m77416c(C4522b.d.f10999m)) {
                        break;
                    }
                }
                break;
            case 13:
                int i6 = this.f65531c.f66589b;
                if ((i6 == 4 || i6 == 3) && i2 == 1) {
                }
                break;
        }
        return z;
    }
}
