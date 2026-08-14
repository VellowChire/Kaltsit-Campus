package com.anythink.core.p212d;

import android.text.TextUtils;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p117d.C4570t;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5173ad;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.p215e.C5273l;
import com.anythink.core.p215e.C5275n;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.d.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5245a {

    /* JADX INFO: renamed from: e */
    private static volatile C5245a f18044e;

    /* JADX INFO: renamed from: a */
    final String f18045a = C5245a.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    private final String f18046b = "sv_request_id";

    /* JADX INFO: renamed from: c */
    private final String f18047c = "sv_price";

    /* JADX INFO: renamed from: d */
    private Map<String, LinkedList<a>> f18048d = new HashMap();

    private C5245a() {
    }

    /* JADX INFO: renamed from: a */
    public static C5245a m14956a() {
        if (f18044e == null) {
            synchronized (C5250b.class) {
                try {
                    if (f18044e == null) {
                        f18044e = new C5245a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f18044e;
    }

    /* JADX INFO: renamed from: a */
    public final void m14962a(C4672n c4672n, C4652bx c4652bx) {
        C5273l c5273lM15756b;
        double d;
        double d2;
        double d3;
        double dM15610L;
        if (c4672n == null || c4652bx == null || (c5273lM15756b = C5275n.m15745a(C4569s.m8182b().m8317g()).m15756b(c4672n.m9532aO())) == null || c4652bx.m9642aH() != 1) {
            return;
        }
        try {
            Map<String, Object> mapM10277h = c4672n.m10277h();
            if (mapM10277h == null) {
                d = -1.0d;
            } else {
                if (c4652bx.m9795n() == 2 && mapM10277h.containsKey("value_micros")) {
                    d2 = Double.parseDouble(mapM10277h.get("value_micros").toString());
                    d3 = 1000.0d;
                } else {
                    if (mapM10277h.containsKey("network_ecpm")) {
                        d2 = Double.parseDouble(mapM10277h.get("network_ecpm").toString());
                        d3 = 100.0d;
                        if (C4559i.k.f11438b.equalsIgnoreCase(c4652bx.m9637aC())) {
                            dM15610L = (d2 / 100.0d) * c5273lM15756b.m15610L();
                            d = dM15610L;
                        }
                    }
                    d = -1.0d;
                }
                dM15610L = d2 / d3;
                d = dM15610L;
            }
            if (d == -1.0d) {
                try {
                    StringBuilder sb = new StringBuilder();
                    sb.append(c4652bx.m9795n());
                    String string = sb.toString();
                    String strM9576G = c4652bx.m9576G();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(c4652bx.m9636aB());
                    C5160f.m14085a(c4672n, c5273lM15756b, string, strM9576G, sb2.toString(), m14955a(c4652bx.m9576G(), c5273lM15756b.m15736t()) > 0.0d ? 2 : 1);
                } catch (Throwable unused) {
                    return;
                }
            }
            c4672n.m10255d(d);
            if (d > 0.0d) {
                c4652bx.m9758f(d);
                m14958a(c4652bx.m9576G(), c4672n.m9533aP(), d, c5273lM15756b.m15736t());
            }
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m14963a(C4672n c4672n, List<C4652bx> list, C5273l c5273l) {
        ListIterator<C4652bx> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            C4652bx next = listIterator.next();
            if (next.m9642aH() == 1) {
                int iM15736t = c5273l.m15736t();
                double dM14955a = m14955a(next.m9576G(), iM15736t);
                if (dM14955a > 0.0d) {
                    next.m9644aJ();
                    next.m9697b(dM14955a);
                    next.m9752e(dM14955a);
                    next.m9740c(c4672n.m10337u() * dM14955a);
                    next.m9782j("estimated");
                    StringBuilder sb = new StringBuilder();
                    sb.append(next.m9795n());
                    C5160f.m14086a(c4672n, c5273l, sb.toString(), next.m9576G(), String.valueOf(dM14955a), String.valueOf(iM15736t), m14961c(next.m9576G()));
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m14958a(String str, String str2, double d, int i) {
        try {
            LinkedList<a> linkedListM14957a = m14957a(str);
            if (linkedListM14957a == null) {
                return;
            }
            if (i == 0) {
                linkedListM14957a.clear();
            } else {
                if (linkedListM14957a.size() >= i - 1) {
                    int size = (linkedListM14957a.size() - i) + 1;
                    for (int i2 = 0; i2 < size; i2++) {
                        linkedListM14957a.removeLast();
                    }
                }
                if (linkedListM14957a.size() < i) {
                    linkedListM14957a.addFirst(new a(str2, d));
                }
            }
            C5185d.m14395a().m14404a(new AnonymousClass1(str, linkedListM14957a));
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    private double m14955a(String str, int i) {
        LinkedList<a> linkedListM14957a = m14957a(str);
        if (linkedListM14957a == null || linkedListM14957a.size() == 0 || i == 0) {
            return -1.0d;
        }
        List<a> listSubList = linkedListM14957a.subList(0, Math.min(i, linkedListM14957a.size()));
        Iterator<a> it = listSubList.iterator();
        double d = 0.0d;
        while (it.hasNext()) {
            d += it.next().f18053b;
        }
        return d / ((double) listSubList.size());
    }

    /* JADX INFO: renamed from: a */
    private synchronized LinkedList<a> m14957a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            LinkedList<a> linkedListM14960b = this.f18048d.get(str);
            if (linkedListM14960b == null) {
                linkedListM14960b = m14960b(str);
                if (linkedListM14960b == null) {
                    linkedListM14960b = new LinkedList<>();
                }
                this.f18048d.put(str, linkedListM14960b);
            }
            return linkedListM14960b;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.d.a$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f18049a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ LinkedList f18050b;

        public AnonymousClass1(String str, LinkedList linkedList) {
            this.f18049a = str;
            this.f18050b = linkedList;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String string;
            if (TextUtils.isEmpty(this.f18049a) || this.f18050b == null) {
                return;
            }
            try {
                JSONArray jSONArray = new JSONArray();
                for (a aVar : this.f18050b) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("sv_request_id", aVar.f18052a);
                    jSONObject.put("sv_price", aVar.f18053b);
                    jSONArray.put(jSONObject);
                }
                string = jSONArray.toString();
            } catch (Throwable unused) {
                string = "";
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            C5173ad.m14315b(C4569s.m8182b().m8317g(), C4570t.b.f11868n, this.f18049a, string);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m14959a(String str, LinkedList<a> linkedList) {
        C5185d.m14395a().m14404a(new AnonymousClass1(str, linkedList));
    }

    /* JADX INFO: renamed from: b */
    private LinkedList<a> m14960b(String str) {
        try {
            String strM14317c = C5173ad.m14317c(C4569s.m8182b().m8317g(), C4570t.b.f11868n, str, "");
            if (TextUtils.isEmpty(strM14317c)) {
                return null;
            }
            LinkedList<a> linkedList = new LinkedList<>();
            try {
                JSONArray jSONArray = new JSONArray(strM14317c);
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        linkedList.add(new a(jSONObjectOptJSONObject.optString("sv_request_id"), jSONObjectOptJSONObject.optDouble("sv_price", 0.0d)));
                    }
                }
            } catch (Throwable unused) {
            }
            return linkedList;
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    private String m14961c(String str) {
        LinkedList<a> linkedListM14957a = m14957a(str);
        if (linkedListM14957a.size() > 0) {
            try {
                JSONObject jSONObject = new JSONObject();
                for (a aVar : linkedListM14957a) {
                    jSONObject.put(aVar.f18052a, aVar.f18053b);
                }
                return jSONObject.toString();
            } catch (Throwable unused) {
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: com.anythink.core.d.a$a */
    public class a {

        /* JADX INFO: renamed from: a */
        public String f18052a;

        /* JADX INFO: renamed from: b */
        public double f18053b;

        public a(String str, double d) {
            this.f18052a = str;
            this.f18053b = d;
        }

        public final String toString() {
            return "ProverbPriceBean{requestId='" + this.f18052a + DinamicTokenizer.TokenSQ + ", impPrice=" + this.f18053b + DinamicTokenizer.TokenRBR;
        }
    }
}
