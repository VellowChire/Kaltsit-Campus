package com.smartdigimkt.p1311d3;

import android.content.Context;
import com.anythink.core.common.p117d.C4570t;
import com.smartdigimkt.p1367m3.C18240c;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19240d;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.p1442y4.AbstractC19261y;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.smartdigimkt.d3.i */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17718i implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f65581a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f65582b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f65583c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f65584d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f65585e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C17722m f65586f;

    public RunnableC17718i(C17722m c17722m, long j, String str, boolean z, int i, int i2) {
        this.f65586f = c17722m;
        this.f65581a = j;
        this.f65582b = str;
        this.f65583c = z;
        this.f65584d = i;
        this.f65585e = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strM78251d;
        synchronized (this.f65586f.f65600f) {
            try {
                try {
                    strM78251d = AbstractC19240d.m78251d(this.f65582b);
                } catch (Throwable unused) {
                    StringBuilder sb = new StringBuilder("cur offset: ");
                    this.f65586f.getClass();
                    sb.append(AbstractC19261y.m78362a(C19229g.m78213f().m78225d(), "sdm_adx_rp_sdk", C4570t.a.f11817E, 0));
                    sb.append(", error string: ");
                    sb.append(this.f65582b);
                    AbstractC19029h.m77935a("handleUpdateInspectInfo error", sb.toString(), C19229g.m78213f().m78227g(), "");
                    strM78251d = null;
                }
                LinkedHashMap linkedHashMapM78328a = AbstractC19247k.m78328a(strM78251d);
                if (!this.f65583c) {
                    if (this.f65584d == 1 || linkedHashMapM78328a.size() == 0) {
                        String str = this.f65586f.f65595a;
                        AbstractC19261y.m78367b(C19229g.m78213f().m78225d(), "sdm_adx_rp_sdk", C4570t.a.f11817E, 0);
                    } else {
                        this.f65586f.getClass();
                        AbstractC19261y.m78367b(C19229g.m78213f().m78225d(), "sdm_adx_rp_sdk", C4570t.a.f11817E, AbstractC19261y.m78362a(C19229g.m78213f().m78225d(), "sdm_adx_rp_sdk", C4570t.a.f11817E, 0) + linkedHashMapM78328a.size());
                        String str2 = this.f65586f.f65595a;
                    }
                }
                Context contextM78225d = C19229g.m78213f().m78225d();
                if (contextM78225d != null) {
                    if (!this.f65586f.f65603i) {
                        ArrayList arrayList = new ArrayList();
                        for (Map.Entry entry : linkedHashMapM78328a.entrySet()) {
                            try {
                                String str3 = (String) entry.getKey();
                                String string = entry.getValue().toString();
                                C17711b c17711b = (C17711b) this.f65586f.f65599e.get(str3);
                                if (c17711b != null) {
                                    arrayList.add(new C17712c(contextM78225d, string, str3, c17711b.f65567b, c17711b.f65568c));
                                } else {
                                    arrayList.add(new C17712c(contextM78225d, string, str3));
                                }
                            } catch (Throwable unused2) {
                            }
                        }
                        if (arrayList.size() > 0) {
                            C17722m.m76625a(this.f65586f, arrayList, true);
                        }
                    }
                    int i = this.f65585e;
                    int size = this.f65586f.f65602h.size();
                    int i2 = this.f65584d;
                    long j = this.f65581a;
                    C18240c c18240c = new C18240c(null, null);
                    c18240c.f67763a = "1004758";
                    c18240c.f67774l = String.valueOf(i);
                    c18240c.f67775m = String.valueOf(size);
                    c18240c.f67776n = String.valueOf(i2);
                    c18240c.f67777o = String.valueOf(j);
                    AbstractC19029h.m77931a(c18240c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
