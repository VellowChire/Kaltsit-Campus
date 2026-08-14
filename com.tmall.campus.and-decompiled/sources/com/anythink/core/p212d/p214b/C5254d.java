package com.anythink.core.p212d.p214b;

import android.text.TextUtils;
import com.anythink.core.api.ATAdRequest;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p117d.C4570t;
import com.anythink.core.common.p121h.AbstractC4651bw;
import com.anythink.core.common.p121h.C4605ad;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4661cf;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p202v.C5173ad;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.p212d.p213a.C5246a;
import com.anythink.core.p212d.p213a.C5247b;
import com.anythink.core.p212d.p213a.C5248c;
import com.anythink.core.p212d.p213a.C5249d;
import com.anythink.core.p215e.C5267f;
import com.anythink.core.p215e.C5273l;
import com.anythink.core.p215e.C5275n;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.d.b.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C5254d implements InterfaceC5252b {

    /* JADX INFO: renamed from: b */
    private static final String f18095b = "PlacementStatisticRecord";

    /* JADX INFO: renamed from: a */
    C5251a f18096a;

    /* JADX INFO: renamed from: c */
    private final C5275n f18097c = C5275n.m15745a(C4569s.m8182b().m8317g());

    /* JADX INFO: renamed from: d */
    private final C5255e f18098d;

    /* JADX INFO: renamed from: e */
    private final C5256f f18099e;

    /* JADX INFO: renamed from: f */
    private final ConcurrentHashMap<String, C5247b> f18100f;

    /* JADX INFO: renamed from: g */
    private final ConcurrentHashMap<String, Boolean> f18101g;

    public C5254d() {
        C5255e c5255eM15045a = C5255e.m15045a();
        this.f18098d = c5255eM15045a;
        this.f18099e = new C5256f(c5255eM15045a);
        this.f18100f = new ConcurrentHashMap<>();
        this.f18101g = new ConcurrentHashMap<>();
        this.f18096a = new C5251a(c5255eM15045a);
    }

    @Override // com.anythink.core.p212d.p214b.InterfaceC5252b
    /* JADX INFO: renamed from: a */
    public final void mo15026a(String str, String str2, int i, ATAdRequest aTAdRequest, C4652bx c4652bx) {
        C5248c c5248c;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if ((c4652bx == null || !c4652bx.m9738bz()) && m15041b(str, 10)) {
            C5246a c5246a = new C5246a();
            if (c4652bx != null) {
                c5246a.m14972b(c4652bx.m9576G());
                C4605ad c4605adM9612Y = c4652bx.m9612Y();
                if (c4605adM9612Y != null) {
                    C4661cf c4661cf = c4605adM9612Y.f12472v;
                    c5246a.m14975c(c4661cf != null ? c4661cf.m9951f() : "");
                }
                c5246a.m14966a(c4652bx.m9584K());
                c5246a.m14971b(c4652bx.m9795n());
            }
            c5246a.m14969a(str2);
            c5246a.m14977d(C4569s.m8182b().m8338r());
            c5246a.m14968a(System.currentTimeMillis());
            c5246a.m14979e(str);
            c5246a.m14974c(10);
            c5246a.m14967a(i);
            if (c4652bx != null && (c5248c = this.f18096a.f18080a.get(str)) != null) {
                c5248c.m15005a(c5246a);
            }
            m15033a(c5246a, aTAdRequest);
        }
    }

    @Override // com.anythink.core.p212d.p214b.InterfaceC5252b
    /* JADX INFO: renamed from: a */
    public final void mo15025a(AbstractC4651bw abstractC4651bw, C4652bx c4652bx) {
        ATAdRequest aTAdRequestM10177a;
        if (abstractC4651bw == null || c4652bx == null || c4652bx.m9738bz()) {
            return;
        }
        String strM9532aO = abstractC4651bw.m9532aO();
        if (!TextUtils.isEmpty(strM9532aO) && m15041b(strM9532aO, 4)) {
            try {
                aTAdRequestM10177a = ((C4672n) abstractC4651bw).m10177a();
            } catch (Exception unused) {
                aTAdRequestM10177a = null;
            }
            C5246a c5246a = new C5246a();
            c5246a.m14969a(abstractC4651bw.m9533aP());
            c5246a.m14979e(abstractC4651bw.m9532aO());
            if (abstractC4651bw instanceof C4672n) {
                c5246a.m14967a(((C4672n) abstractC4651bw).m10175Z());
            }
            c5246a.m14972b(c4652bx.m9576G());
            C4605ad c4605adM9612Y = c4652bx.m9612Y();
            if (c4605adM9612Y != null) {
                C4661cf c4661cf = c4605adM9612Y.f12472v;
                c5246a.m14975c(c4661cf != null ? c4661cf.m9951f() : "");
            }
            c5246a.m14966a(c4652bx.m9645aK() > 0.0d ? c4652bx.m9645aK() : c4652bx.m9584K());
            c5246a.m14971b(c4652bx.m9795n());
            c5246a.m14977d(C4569s.m8182b().m8338r());
            c5246a.m14968a(System.currentTimeMillis());
            c5246a.m14974c(4);
            m15033a(c5246a, aTAdRequestM10177a);
        }
    }

    @Override // com.anythink.core.p212d.p214b.InterfaceC5252b
    /* JADX INFO: renamed from: a */
    public final List<C5246a> mo15021a(int i, String str, int i2) {
        C5255e c5255e = this.f18098d;
        if (c5255e != null) {
            return c5255e.m15047a(i, str, i2);
        }
        return null;
    }

    @Override // com.anythink.core.p212d.p214b.InterfaceC5252b
    /* JADX INFO: renamed from: a */
    public final JSONObject mo15022a(String str) {
        return mo15023a(str, 0);
    }

    @Override // com.anythink.core.p212d.p214b.InterfaceC5252b
    /* JADX INFO: renamed from: a */
    public final JSONObject mo15023a(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C5247b c5247bM15042c = m15042c(str);
        if (c5247bM15042c.m14992b()) {
            return mo15024a(str, i, c5247bM15042c.m14987a());
        }
        return null;
    }

    @Override // com.anythink.core.p212d.p214b.InterfaceC5252b
    /* JADX INFO: renamed from: a */
    public final JSONObject mo15024a(String str, int i, int i2) {
        JSONObject jSONObject;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            jSONObject = new JSONObject();
            if (i == 4) {
                JSONArray jSONArrayM15040b = m15040b(4, str, i2);
                if (jSONArrayM15040b != null) {
                    jSONObject.put("imp", jSONArrayM15040b);
                }
            } else if (i == 10) {
                JSONArray jSONArrayM15040b2 = m15040b(10, str, i2);
                if (jSONArrayM15040b2 != null) {
                    jSONObject.put(AtomString.ATOM_EXT_fill, jSONArrayM15040b2);
                }
            } else {
                JSONArray jSONArrayM15040b3 = m15040b(10, str, i2);
                if (jSONArrayM15040b3 != null) {
                    jSONObject.put(AtomString.ATOM_EXT_fill, jSONArrayM15040b3);
                }
                JSONArray jSONArrayM15040b4 = m15040b(4, str, i2);
                if (jSONArrayM15040b4 != null) {
                    jSONObject.put("imp", jSONArrayM15040b4);
                }
                jSONObject.put("def_ecpm", String.valueOf(m15030a(str, jSONArrayM15040b4)));
            }
        } catch (Exception unused) {
        }
        if (jSONObject.length() > 0) {
            return jSONObject;
        }
        return null;
    }

    @Override // com.anythink.core.p212d.p214b.InterfaceC5252b
    /* JADX INFO: renamed from: b */
    public final void mo15027b(String str) {
        m15036a(str, m15042c(str));
    }

    @Override // com.anythink.core.p212d.p214b.InterfaceC5252b
    /* JADX INFO: renamed from: a */
    public final C5249d mo15020a(String str, int i, C5267f c5267f) {
        C5251a c5251a = this.f18096a;
        C5248c c5248c = c5251a.f18080a.get(str);
        int i2 = c5267f.m15393a() == 1 ? i : -1;
        if (c5248c == null || !c5248c.m15008b(c5267f) || c5248c.m15003a(i2) == null) {
            c5248c = new C5248c();
            c5248c.m15006a(c5267f);
            int iM15395c = c5267f.m15395c();
            long jCurrentTimeMillis = System.currentTimeMillis() - (((long) (c5267f.m15394b() * 86400)) * 1000);
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(jCurrentTimeMillis);
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            c5248c.m15004a(i2, c5251a.f18081b.m15048a(str, i2, calendar.getTimeInMillis(), iM15395c));
            c5251a.f18080a.put(str, c5248c);
        } else {
            c5248c.m15009c(i);
        }
        return c5248c.m15007b(i2);
    }

    /* JADX INFO: renamed from: a */
    private void m15033a(C5246a c5246a, ATAdRequest aTAdRequest) {
        String strM14984j = c5246a.m14984j();
        C5247b c5247bM15042c = m15042c(strM14984j);
        C5255e c5255e = this.f18098d;
        if (c5255e != null) {
            c5255e.m15049a(c5246a);
        }
        if (c5246a.m14985k() == 4) {
            m15035a(strM14984j, c5247bM15042c, aTAdRequest);
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m15041b(String str, int i) {
        C5247b c5247bM15042c = m15042c(str);
        boolean z = c5247bM15042c.m14994c() || c5247bM15042c.m15000h();
        Boolean bool = this.f18101g.get(str);
        if (bool != null) {
            boolean zEquals = Boolean.TRUE.equals(bool);
            if (!z && zEquals) {
                m15043d(str);
            }
        } else if (!z) {
            m15043d(str);
        }
        this.f18101g.put(str, Boolean.valueOf(z));
        return i == 4 ? c5247bM15042c.m14994c() : z;
    }

    /* JADX INFO: renamed from: a */
    private double m15030a(String str, JSONArray jSONArray) {
        C5247b c5247bM15042c = m15042c(str);
        if (!c5247bM15042c.m14997e()) {
            return c5247bM15042c.m14999g();
        }
        if (jSONArray == null) {
            return -1.0d;
        }
        try {
            if (jSONArray.length() > 0) {
                return jSONArray.getJSONObject(0).getDouble("ecpm");
            }
            return -1.0d;
        } catch (Exception unused) {
            return -1.0d;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m15035a(String str, C5247b c5247b, ATAdRequest aTAdRequest) {
        double[][] dArrM14998f;
        if (c5247b == null || (dArrM14998f = c5247b.m14998f()) == null) {
            return;
        }
        if (c5247b.m14997e()) {
            m15034a(str, aTAdRequest);
            return;
        }
        double[] dArrM15036a = m15036a(str, c5247b);
        double d = dArrM15036a[0];
        double d2 = dArrM15036a[1];
        if (d == d2) {
            return;
        }
        double[] dArrM15037a = d > 0.0d ? m15037a(dArrM14998f, d) : null;
        double[] dArrM15037a2 = d2 > 0.0d ? m15037a(dArrM14998f, d2) : null;
        if (dArrM15037a == null) {
            if (dArrM15037a2 == null) {
                return;
            }
        } else if (dArrM15037a2 != null && dArrM15037a[0] == dArrM15037a2[0] && dArrM15037a[1] == dArrM15037a2[1]) {
            return;
        }
        m15034a(str, aTAdRequest);
    }

    /* JADX INFO: renamed from: b */
    private JSONArray m15040b(int i, String str, int i2) {
        List<C5246a> listMo15021a = mo15021a(i, str, i2);
        if (listMo15021a == null || listMo15021a.size() == 0) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<C5246a> it = listMo15021a.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().m14983i());
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: c */
    private C5247b m15042c(String str) {
        C5273l c5273lM15756b = this.f18097c.m15756b(str);
        C5247b c5247b = this.f18100f.get(str);
        if (c5247b == null) {
            c5247b = new C5247b();
            String strM14317c = C5173ad.m14317c(C4569s.m8182b().m8317g(), C4570t.b.f11857c, str, "");
            if (!TextUtils.isEmpty(strM14317c)) {
                try {
                    c5247b.m14988a(Double.parseDouble(strM14317c));
                } catch (Exception unused) {
                }
            }
            this.f18100f.put(str, c5247b);
        }
        if (c5273lM15756b != null) {
            c5247b.m14989a(c5273lM15756b.m15648aR());
            c5247b.m14990a(c5273lM15756b.m15651aU());
            c5247b.m14991b(c5273lM15756b.m15650aT());
            c5247b.m14993c(c5273lM15756b.m15653aW());
            c5247b.m14996d(c5273lM15756b.m15726j() != null ? 1 : 2);
        }
        return c5247b;
    }

    /* JADX INFO: renamed from: d */
    private void m15043d(final String str) {
        C5185d.m14395a().m14409b(new Runnable() { // from class: com.anythink.core.d.b.d.1
            @Override // java.lang.Runnable
            public final void run() {
                C5254d.this.f18100f.remove(str);
                C5254d.this.f18098d.m15050a(str);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private static C5246a m15031a(String str, String str2, int i, C4652bx c4652bx) {
        C5246a c5246a = new C5246a();
        if (c4652bx != null) {
            c5246a.m14972b(c4652bx.m9576G());
            C4605ad c4605adM9612Y = c4652bx.m9612Y();
            if (c4605adM9612Y != null) {
                C4661cf c4661cf = c4605adM9612Y.f12472v;
                c5246a.m14975c(c4661cf != null ? c4661cf.m9951f() : "");
            }
            c5246a.m14966a(c4652bx.m9584K());
            c5246a.m14971b(c4652bx.m9795n());
        }
        c5246a.m14969a(str);
        c5246a.m14977d(C4569s.m8182b().m8338r());
        c5246a.m14968a(System.currentTimeMillis());
        c5246a.m14979e(str2);
        c5246a.m14974c(10);
        c5246a.m14967a(i);
        return c5246a;
    }

    /* JADX INFO: renamed from: b */
    private static C5246a m15038b(AbstractC4651bw abstractC4651bw, C4652bx c4652bx) {
        C5246a c5246a = new C5246a();
        if (abstractC4651bw != null) {
            c5246a.m14969a(abstractC4651bw.m9533aP());
            c5246a.m14979e(abstractC4651bw.m9532aO());
            if (abstractC4651bw instanceof C4672n) {
                c5246a.m14967a(((C4672n) abstractC4651bw).m10175Z());
            }
        }
        if (c4652bx != null) {
            c5246a.m14972b(c4652bx.m9576G());
            C4605ad c4605adM9612Y = c4652bx.m9612Y();
            if (c4605adM9612Y != null) {
                C4661cf c4661cf = c4605adM9612Y.f12472v;
                c5246a.m14975c(c4661cf != null ? c4661cf.m9951f() : "");
            }
            c5246a.m14966a(c4652bx.m9645aK() > 0.0d ? c4652bx.m9645aK() : c4652bx.m9584K());
            c5246a.m14971b(c4652bx.m9795n());
        }
        c5246a.m14977d(C4569s.m8182b().m8338r());
        c5246a.m14968a(System.currentTimeMillis());
        c5246a.m14974c(4);
        return c5246a;
    }

    /* JADX INFO: renamed from: a */
    private double[] m15036a(String str, C5247b c5247b) {
        if (c5247b == null || c5247b.m14997e()) {
            return new double[]{-1.0d, -1.0d};
        }
        double dM15053a = this.f18099e.m15053a(c5247b.m14995d(), str);
        double dM14999g = c5247b.m14999g();
        if (dM14999g != dM15053a) {
            c5247b.m14988a(dM15053a);
            this.f18100f.put(str, c5247b);
            C5173ad.m14315b(C4569s.m8182b().m8317g(), C4570t.b.f11857c, str, String.valueOf(dM15053a));
        }
        return new double[]{dM15053a, dM14999g};
    }

    /* JADX INFO: renamed from: a */
    private static double[] m15037a(double[][] dArr, double d) {
        for (double[] dArr2 : dArr) {
            if (dArr2.length == 2) {
                double d2 = dArr2[0];
                double d3 = dArr2[1];
                if (d >= d2 && d <= d3) {
                    return dArr2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private void m15034a(String str, ATAdRequest aTAdRequest) {
        C4569s c4569sM8182b = C4569s.m8182b();
        this.f18097c.m15753a(this.f18097c.m15760e(str), c4569sM8182b.m8334p(), c4569sM8182b.m8337q(), str, null, null, 2, true, aTAdRequest, true, C4559i.ac.f11316g);
    }
}
