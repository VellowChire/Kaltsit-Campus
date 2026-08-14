package com.anythink.core.p109c;

import android.text.TextUtils;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.common.p114a.C4521a;
import com.anythink.core.common.p121h.C4601a;
import com.anythink.core.common.p121h.C4605ad;
import com.anythink.core.common.p121h.C4625ax;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p121h.C4684z;
import com.anythink.core.common.p202v.C5172ac;
import com.anythink.core.common.p202v.C5201o;
import com.anythink.core.common.p205w.C5243i;
import com.anythink.core.p109c.p111b.InterfaceC4506b;
import com.anythink.core.p109c.p112c.C4509a;
import com.anythink.core.p109c.p113d.C4515c;
import com.anythink.core.p215e.C5273l;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.c.d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4512d {

    /* JADX INFO: renamed from: f */
    protected C4601a f10802f;

    /* JADX INFO: renamed from: g */
    protected boolean f10803g;

    /* JADX INFO: renamed from: j */
    protected long f10806j;

    /* JADX INFO: renamed from: a */
    private final String f10801a = getClass().getSimpleName() + SymbolExpUtil.SYMBOL_COLON;

    /* JADX INFO: renamed from: h */
    protected AtomicBoolean f10804h = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i */
    protected AtomicBoolean f10805i = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a */
    public abstract void mo7583a();

    /* JADX INFO: renamed from: a */
    public abstract void mo7584a(InterfaceC4506b interfaceC4506b);

    /* JADX INFO: renamed from: a */
    public abstract void mo7585a(C4652bx c4652bx, C4684z c4684z, long j);

    public AbstractC4512d(C4601a c4601a) {
        this.f10802f = c4601a;
    }

    /* JADX INFO: renamed from: a */
    public void mo7657a(boolean z) {
        this.f10803g = z;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m7660c() {
        return this.f10804h.get();
    }

    /* JADX INFO: renamed from: a */
    public static JSONArray m7645a(List<C4652bx> list) {
        JSONArray jSONArray = new JSONArray();
        try {
            for (C4652bx c4652bx : list) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("network_firm_id", c4652bx.m9795n());
                jSONObject.put("ad_source_id", c4652bx.m9576G());
                jSONObject.put("content", c4652bx.m9811r());
                if (!TextUtils.isEmpty(c4652bx.m9588M())) {
                    jSONObject.put("error", c4652bx.m9588M());
                }
                jSONArray.put(jSONObject);
            }
        } catch (Exception unused) {
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: b */
    public static JSONArray m7650b(List<C4509a> list) {
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator<C4509a> it = list.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectM7631a = it.next().m7631a();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("network_firm_id", 67);
                if (jSONObjectM7631a.has(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.DIRECTLY_AD_SOURCEIDS)) {
                    jSONObject.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.DIRECTLY_AD_SOURCEIDS, jSONObjectM7631a.get(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.DIRECTLY_AD_SOURCEIDS));
                }
                jSONArray.put(jSONObject);
            }
        } catch (Exception unused) {
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: a */
    public static void m7648a(C4652bx c4652bx, String str, long j, int i) {
        c4652bx.m9754e(j);
        c4652bx.m9697b(0.0d);
        c4652bx.m9752e(0.0d);
        c4652bx.m9784k(i);
        c4652bx.m9791m();
        if (TextUtils.isEmpty(str)) {
            c4652bx.m9777i("bid error");
        } else {
            c4652bx.m9777i(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m7649a(boolean z, C4652bx c4652bx, C4684z c4684z) {
        double dM9695az = c4652bx.m9695az();
        boolean z2 = false;
        if (z && dM9695az > 0.0d && c4684z.getPrice() < dM9695az) {
            z2 = true;
        }
        if (z2) {
            c4652bx.m9674ag(1);
        }
        return z2;
    }

    /* JADX INFO: renamed from: a */
    private void m7646a(C4605ad c4605ad, C4652bx c4652bx) {
        C4625ax c4625ax = new C4625ax(6, c4652bx, this.f10802f.f12372s, c4605ad.getSortPrice());
        m7647a(c4625ax, c4652bx);
        C4515c.m7690a(c4605ad, c4625ax, true, 23);
    }

    /* JADX INFO: renamed from: a */
    private static void m7647a(C4625ax c4625ax, C4652bx c4652bx) {
        if (c4652bx != null) {
            int iM9706bE = c4652bx.m9706bE();
            if (iM9706bE == 1) {
                c4625ax.m9144d(c4652bx.m9695az());
            } else if (iM9706bE == 2) {
                c4625ax.m9139b(c4652bx.m9708bG());
                c4625ax.m9144d(c4652bx.m9707bF());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m7651b(C4605ad c4605ad, C4652bx c4652bx) {
        C4625ax c4625ax = new C4625ax(9, c4652bx, this.f10802f.f12372s, c4605ad.getSortPrice());
        m7647a(c4625ax, c4652bx);
        C4515c.m7690a(c4605ad, c4625ax, true, 33);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m7656a(C4652bx c4652bx, C4605ad c4605ad) {
        double sortPrice;
        boolean z;
        double d;
        double sortPrice2;
        if (c4605ad == null) {
            return;
        }
        c4605ad.m8860b(this.f10802f.f12357d);
        c4605ad.setOriginRequestId(this.f10802f.f12357d);
        C4605ad c4605adM7762a = C4517f.m7755a().m7762a(this.f10802f.f12358e, c4652bx);
        if (c4605adM7762a != null) {
            boolean zM8858a = c4605adM7762a.m8858a();
            if (zM8858a || c4605ad.getSortPrice() > c4605adM7762a.getSortPrice()) {
                sortPrice = c4605ad.getSortPrice();
                if (zM8858a) {
                    C4515c.m7690a(c4605adM7762a, new C4625ax(1, c4652bx, this.f10802f.f12372s, sortPrice), true, 25);
                } else {
                    z = true;
                    sortPrice2 = sortPrice;
                }
            } else {
                sortPrice2 = c4605adM7762a.getSortPrice();
                z = false;
            }
            d = sortPrice2;
            if (!z) {
                if (c4605adM7762a != null) {
                    try {
                        C4515c.m7690a(c4605adM7762a, new C4625ax(2, c4652bx, this.f10802f.f12372s, d), true, 26);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
                c4652bx.m9626a(c4605ad, 2, 0, 1);
                if (c4652bx.m9608W() != 2) {
                    C4517f c4517fM7755a = C4517f.m7755a();
                    String str = this.f10802f.f12358e;
                    c4517fM7755a.f10934a.put(str + c4605ad.f12461k, c4605ad);
                    if (c4652bx.m9689at()) {
                        C4521a.m7805a().m7817a(str, c4605ad);
                        return;
                    }
                    return;
                }
                return;
            }
            try {
                C4515c.m7690a(c4605ad, new C4625ax(2, c4652bx, this.f10802f.f12372s, d), false, 27);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            c4652bx.m9626a(c4605adM7762a, 1, 0, 1);
            return;
        }
        sortPrice = c4605ad.getSortPrice();
        z = true;
        d = sortPrice;
        if (!z) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m7658a(C4652bx c4652bx, String str, int i) {
        return m7659a(c4652bx, str, i, 0);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m7659a(C4652bx c4652bx, String str, int i, int i2) {
        C4605ad c4605adM7762a = C4517f.m7755a().m7762a(this.f10802f.f12358e, c4652bx);
        if (c4605adM7762a != null && !c4605adM7762a.m8858a()) {
            if (C5172ac.m14293a(0, this.f10802f.f12372s, c4652bx, c4605adM7762a) != null) {
                return false;
            }
            c4652bx.m9626a(c4605adM7762a, 0, i, i2);
            c4652bx.m9777i(str);
            return true;
        }
        if (c4605adM7762a != null) {
            try {
                C4672n c4672nM10210ag = this.f10802f.f12372s.m10210ag();
                c4672nM10210ag.m9515K(c4605adM7762a.m8861c());
                c4672nM10210ag.m9509E(c4605adM7762a.m8882w());
                c4672nM10210ag.m9517M(c4605adM7762a.getOriginRequestId());
                C4515c.m7690a(c4605adM7762a, new C4625ax(1, c4652bx, c4672nM10210ag), true, 25);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m7654a(int i, C4684z c4684z, double d, boolean z) {
        double dOptDouble;
        if (i != 28) {
            return;
        }
        JSONObject jSONObjectM15601C = this.f10802f.f12367n.m9907a().m15601C();
        if (jSONObjectM15601C != null) {
            dOptDouble = jSONObjectM15601C.optDouble(String.valueOf(i));
            if (dOptDouble <= 0.0d || dOptDouble > 1.0d) {
                dOptDouble = 0.95d;
            }
        }
        double dMax = c4684z.originPrice * dOptDouble;
        C5243i c5243i = this.f10802f.f12378y;
        List<C4652bx> listM14941a = c5243i != null ? c5243i.m14941a() : null;
        if (listM14941a != null) {
            Iterator<C4652bx> it = listM14941a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                double dM14603a = C5201o.m14603a(it.next());
                if (dM14603a < c4684z.originPrice) {
                    dMax = Math.max(dMax, dM14603a);
                    break;
                }
            }
        }
        double dMax2 = Math.max(dMax, d);
        double dRandom = dMax2 + (Math.random() * (c4684z.originPrice - dMax2));
        c4684z.setPrice(dRandom);
        if (z) {
            c4684z.setSortPrice(dRandom);
        }
    }

    /* JADX INFO: renamed from: a */
    public final double m7653a(C4652bx c4652bx) {
        if (c4652bx.m9693ax() == null) {
            return 1.0d;
        }
        return m7644a(this.f10802f.f12367n.m9907a(), c4652bx.m9693ax());
    }

    /* JADX INFO: renamed from: a */
    private double m7643a(double d, ATAdConst.CURRENCY currency) {
        return currency == null ? d : d * m7644a(this.f10802f.f12367n.m9907a(), currency);
    }

    /* JADX INFO: renamed from: a */
    private static double m7644a(C5273l c5273l, ATAdConst.CURRENCY currency) {
        if (c5273l == null) {
            return 1.0d;
        }
        if (currency == ATAdConst.CURRENCY.RMB_CENT) {
            return (1.0d / c5273l.m15610L()) * 100.0d;
        }
        if (currency == ATAdConst.CURRENCY.RMB) {
            return 1.0d / c5273l.m15610L();
        }
        return 1.0d;
    }

    /* JADX INFO: renamed from: a */
    public final double m7652a(double d, C4652bx c4652bx) {
        double dM15610L;
        if (c4652bx.m9693ax() == null) {
            return d;
        }
        C5273l c5273lM9907a = this.f10802f.f12367n.m9907a();
        if (c4652bx.m9693ax() == ATAdConst.CURRENCY.RMB) {
            dM15610L = c5273lM9907a.m15610L();
        } else {
            if (c4652bx.m9693ax() != ATAdConst.CURRENCY.RMB_CENT) {
                return d;
            }
            d /= 100.0d;
            dM15610L = c5273lM9907a.m15610L();
        }
        return d * dM15610L;
    }

    /* JADX INFO: renamed from: a */
    public final void m7655a(long j) {
        this.f10806j = j;
    }
}
