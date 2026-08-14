package com.smartdigimkt.p1311d3;

import android.text.TextUtils;
import com.anythink.core.common.p157m.C4902f;
import com.kuaishou.weapon.p887p0.C12930bg;
import com.smartdigimkt.p1407t.C18926f;
import com.smartdigimkt.p1424v4.C19111d;
import com.smartdigimkt.p1430w4.C19181a;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.AbstractC19230h;
import com.smartdigimkt.p1440y2.C19229g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.smartdigimkt.d3.m */
/* JADX INFO: loaded from: classes6.dex */
public final class C17722m {

    /* JADX INFO: renamed from: n */
    public static C17722m f65594n;

    /* JADX INFO: renamed from: b */
    public long f65596b;

    /* JADX INFO: renamed from: g */
    public RunnableC17720k f65601g;

    /* JADX INFO: renamed from: m */
    public C18926f f65607m;

    /* JADX INFO: renamed from: a */
    public final String f65595a = C17722m.class.getSimpleName();

    /* JADX INFO: renamed from: h */
    public final Set f65602h = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: j */
    public long f65604j = C12930bg.f54279s;

    /* JADX INFO: renamed from: k */
    public final CopyOnWriteArrayList f65605k = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: l */
    public Long f65606l = null;

    /* JADX INFO: renamed from: f */
    public final Object f65600f = new Object();

    /* JADX INFO: renamed from: c */
    public final ConcurrentLinkedQueue f65597c = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: d */
    public final ConcurrentHashMap f65598d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e */
    public final ConcurrentHashMap f65599e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: i */
    public boolean f65603i = false;

    public C17722m() {
        this.f65596b = 0L;
        this.f65596b = Math.max(0L, AbstractC19230h.f70898g);
        C19181a c19181aM78058a = C19111d.m78055c().m78058a();
        if (c19181aM78058a != null && !c19181aM78058a.f70662f) {
            this.f65596b = c19181aM78058a.f70642M;
        }
        C19202e.m78157a().m78163a(new RunnableC17716g(this), 0L, 17);
    }

    /* JADX INFO: renamed from: b */
    public static C17722m m76626b() {
        if (f65594n == null) {
            synchronized (C17722m.class) {
                try {
                    if (f65594n == null) {
                        f65594n = new C17722m();
                    }
                } finally {
                }
            }
        }
        return f65594n;
    }

    /* JADX INFO: renamed from: a */
    public final void m76629a(String str, int i, long j, int i2, boolean z) {
        this.f65596b = j;
        this.f65603i = (i2 == 1 || C19229g.m78213f().m78221a(C4902f.f15185bH)) ? false : true;
        if (C19229g.m78213f().m78221a(C4902f.f15184bG) || TextUtils.isEmpty(str)) {
            return;
        }
        C19202e.m78157a().m78163a(new RunnableC17718i(this, j, str, z, i, i2), 0L, 2);
    }

    /* JADX INFO: renamed from: c */
    public final JSONArray[] m76630c() {
        JSONArray[] jSONArrayArr = new JSONArray[2];
        try {
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = new JSONArray();
            Iterator it = this.f65599e.keySet().iterator();
            while (it.hasNext()) {
                C17711b c17711b = (C17711b) this.f65599e.get((String) it.next());
                if (c17711b != null && c17711b.f65568c) {
                    jSONArray.put(Long.parseLong(c17711b.f65571f));
                    jSONArray2.put(Math.floor(((System.currentTimeMillis() - c17711b.f65567b) / 1000.0d) / 3600.0d));
                }
            }
            jSONArrayArr[0] = jSONArray;
            jSONArrayArr[1] = jSONArray2;
        } catch (Throwable unused) {
        }
        return jSONArrayArr;
    }

    /* JADX INFO: renamed from: a */
    public static void m76625a(C17722m c17722m, ArrayList arrayList, boolean z) {
        synchronized (c17722m.f65600f) {
            try {
                if (arrayList.size() > 0) {
                    if (z && arrayList.size() > 0) {
                        for (int i = 0; i < arrayList.size(); i++) {
                            c17722m.f65605k.add(((AbstractC17713d) arrayList.get(i)).f65573a);
                        }
                    }
                    c17722m.f65597c.addAll(arrayList);
                    c17722m.m76627a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76627a() {
        synchronized (this.f65600f) {
            try {
                if (this.f65596b >= 0 && this.f65597c.size() > 0 && this.f65601g == null) {
                    AbstractC17713d abstractC17713d = (AbstractC17713d) this.f65597c.poll();
                    if (abstractC17713d != null) {
                        RunnableC17720k runnableC17720k = new RunnableC17720k(this, abstractC17713d);
                        this.f65601g = runnableC17720k;
                        C19202e.m78157a().m78163a(runnableC17720k, 0L, 17);
                    } else {
                        m76627a();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m76624a(C17722m c17722m) {
        synchronized (c17722m.f65600f) {
            try {
                if (c17722m.f65601g != null) {
                    c17722m.f65601g = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76628a(C18926f c18926f) {
        synchronized (this.f65600f) {
            this.f65607m = c18926f;
        }
    }
}
