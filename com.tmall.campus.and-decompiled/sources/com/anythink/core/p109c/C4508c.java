package com.anythink.core.p109c;

import android.os.SystemClock;
import com.anythink.core.common.C4813k;
import com.anythink.core.common.C5131u;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4601a;
import com.anythink.core.common.p121h.C4604ac;
import com.anythink.core.common.p121h.C4605ad;
import com.anythink.core.common.p121h.C4619ar;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4657cb;
import com.anythink.core.common.p121h.C4684z;
import com.anythink.core.common.p143j.C4809a;
import com.anythink.core.common.p157m.InterfaceC4915s;
import com.anythink.core.common.p202v.C5178ai;
import com.anythink.core.common.p202v.C5201o;
import com.anythink.core.common.p205w.C5243i;
import com.anythink.core.p109c.p110a.C4502a;
import com.anythink.core.p109c.p110a.C4503b;
import com.anythink.core.p212d.p214b.C5255e;
import com.anythink.core.p215e.C5273l;
import com.anythink.core.p215e.C5275n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.c.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4508c extends AbstractC4516e {

    /* JADX INFO: renamed from: a */
    String f10786a;

    /* JADX INFO: renamed from: b */
    List<C4652bx> f10787b;

    /* JADX INFO: renamed from: c */
    List<C4652bx> f10788c;

    /* JADX INFO: renamed from: d */
    boolean f10789d;

    /* JADX INFO: renamed from: e */
    boolean f10790e;

    public C4508c(C4601a c4601a, List<C4652bx> list) {
        super(c4601a);
        this.f10786a = C5201o.m14611a(c4601a.f12355b, this.f10899p, this.f10900q, c4601a.f12359f, 0).toString();
        C5243i c5243i = c4601a.f12378y;
        this.f10787b = c5243i != null ? c5243i.m14941a() : null;
        this.f10788c = list != null ? new ArrayList(list) : null;
    }

    @Override // com.anythink.core.p109c.AbstractC4516e
    /* JADX INFO: renamed from: a */
    public final synchronized void mo7629a(List<JSONObject> list, Map<String, C4652bx> map, Map<String, JSONObject> map2) {
        super.mo7629a(list, map, map2);
        C5131u.m13896a(this.f10802f.f12355b).m13900a(this.f10802f.f12358e);
        this.f10789d = false;
        this.f10790e = false;
        try {
            Iterator<Map.Entry<String, C4652bx>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                try {
                    C4652bx value = it.next().getValue();
                    if (value.m9795n() == 66) {
                        this.f10789d = true;
                    } else if (value.m9795n() == 6) {
                        this.f10790e = true;
                    }
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable unused2) {
        }
    }

    @Override // com.anythink.core.p109c.AbstractC4516e
    /* JADX INFO: renamed from: a */
    public final void mo7628a(List<JSONObject> list, InterfaceC4915s interfaceC4915s) {
        long j;
        long j2;
        C4619ar c4619ar;
        C4619ar c4619ar2;
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        m7626b(jSONArray2);
        m7625a(jSONArray);
        C4503b c4503b = new C4503b();
        c4503b.f10724a = this.f10786a;
        c4503b.f10725b = jSONArray2.toString();
        c4503b.f10729f = this.f10802f.f12367n.m9907a().m15640aJ();
        String string = jSONArray.length() > 0 ? jSONArray.toString() : "";
        C4657cb c4657cb = this.f10802f.f12375v;
        if (c4657cb != null) {
            c4503b.f10727d = c4657cb.m9889a().toString();
        }
        c4503b.f10728e = string;
        c4503b.f10730g = this.f10802f.f12367n.m9907a().m15600B();
        c4503b.f10731h = m7627f();
        C4604ac c4604ac = this.f10802f.f12377x;
        c4503b.f10732i = c4604ac != null ? c4604ac.m8838h() : "";
        C4601a c4601a = this.f10802f;
        String str = c4601a.f12347B;
        c4503b.f10733j = str != null ? str : "";
        c4503b.f10734k = c4601a.f12372s.m9521aD();
        C4601a c4601a2 = this.f10802f;
        if (c4601a2 == null || (c4619ar2 = c4601a2.f12356c) == null) {
            j = 0;
            j2 = 0;
        } else {
            j = c4619ar2.f12592k;
            j2 = c4619ar2.f12589h;
        }
        if (j > 0) {
            c4503b.f10735l = this.f10903t - c4601a2.f12356c.f12592k;
            c4503b.f10736m = SystemClock.elapsedRealtime() - this.f10802f.f12356c.f12592k;
        }
        c4503b.f10737n = this.f10806j;
        c4503b.f10740q = j2;
        c4503b.f10739p = this.f10802f.f12367n.m9915i();
        C5273l c5273lM9907a = this.f10802f.f12367n.m9907a();
        if (c5273lM9907a != null) {
            c4503b.f10738o = c5273lM9907a.m15624Z();
        }
        c4503b.f10741r = C5275n.m15745a(this.f10802f.f12355b).m15765j(this.f10900q);
        c4503b.f10742s = (System.currentTimeMillis() - C4569s.m8182b().m8278aa()) - c4503b.f10736m;
        C4601a c4601a3 = this.f10802f;
        c4503b.f10743t = (c4601a3 == null || (c4619ar = c4601a3.f12356c) == null) ? null : c4619ar.m9078b();
        C4502a c4502a = new C4502a(this.f10901r, this.f10900q, this.f10899p, list, 0, c5273lM9907a);
        c4502a.m7589a(c4503b);
        c4502a.mo7194a(0, interfaceC4915s);
    }

    /* JADX INFO: renamed from: f */
    private String m7627f() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("refresh", this.f10802f.f12372s.m10165U());
            C4809a.m11377a().m11392a(jSONObject);
        } catch (Throwable unused) {
        }
        return jSONObject.toString();
    }

    @Override // com.anythink.core.p109c.AbstractC4516e
    /* JADX INFO: renamed from: b */
    public final String mo7630b() {
        return this.f10802f.f12365l;
    }

    @Override // com.anythink.core.p109c.AbstractC4516e, com.anythink.core.p109c.AbstractC4512d
    /* JADX INFO: renamed from: a */
    public final void mo7585a(C4652bx c4652bx, C4684z c4684z, long j) {
        super.mo7585a(c4652bx, c4684z, j);
    }

    /* JADX INFO: renamed from: a */
    private void m7625a(JSONArray jSONArray) {
        List<C4652bx> list = this.f10788c;
        if (list != null) {
            Iterator<C4652bx> it = list.iterator();
            while (it.hasNext()) {
                List<C4657cb.a> listM14348a = C5178ai.m14348a(this.f10900q, it.next());
                if (listM14348a != null && listM14348a.size() > 0) {
                    Iterator<C4657cb.a> it2 = listM14348a.iterator();
                    while (it2.hasNext()) {
                        jSONArray.put(it2.next().m9896a());
                    }
                }
            }
        }
        List<C4652bx> list2 = this.f10787b;
        if (list2 != null) {
            Iterator<C4652bx> it3 = list2.iterator();
            while (it3.hasNext()) {
                List<C4657cb.a> listM14348a2 = C5178ai.m14348a(this.f10900q, it3.next());
                if (listM14348a2 != null && listM14348a2.size() > 0) {
                    Iterator<C4657cb.a> it4 = listM14348a2.iterator();
                    while (it4.hasNext()) {
                        jSONArray.put(it4.next().m9896a());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m7626b(JSONArray jSONArray) {
        C5243i c5243i = this.f10802f.f12378y;
        List<C4652bx> listM14941a = c5243i != null ? c5243i.m14941a() : null;
        if (listM14941a != null) {
            int size = listM14941a.size();
            for (int i = 0; i < size; i++) {
                C4652bx c4652bx = listM14941a.get(i);
                if (!c4652bx.m9691av()) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("ad_source_id", c4652bx.m9576G());
                        jSONObject.put(C5255e.a.f18114h, c4652bx.m9584K());
                        C4605ad c4605adM9612Y = c4652bx.m9612Y();
                        if (c4605adM9612Y != null) {
                            jSONObject.put("tp_bid_id", c4605adM9612Y.f12457g);
                        }
                        jSONObject.put(C4813k.f14687ap, c4652bx.m9636aB());
                        jSONArray.put(jSONObject);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            }
        }
    }
}
