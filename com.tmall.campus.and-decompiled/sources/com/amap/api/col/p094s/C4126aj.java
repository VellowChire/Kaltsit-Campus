package com.amap.api.col.p094s;

import com.amap.api.col.p094s.C4125ai;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: com.amap.api.col.s.aj */
/* JADX INFO: compiled from: RequestCacheWorker.java */
/* JADX INFO: loaded from: classes2.dex */
public class C4126aj {

    /* JADX INFO: renamed from: a */
    public boolean f8115a = true;

    /* JADX INFO: renamed from: b */
    public long f8116b = 86400;

    /* JADX INFO: renamed from: c */
    public int f8117c = 10;

    /* JADX INFO: renamed from: d */
    public long f8118d = 0;

    /* JADX INFO: renamed from: e */
    public final LinkedHashMap<C4125ai.b, Object> f8119e = new LinkedHashMap<>();

    /* JADX INFO: renamed from: f */
    public final Object f8120f = new Object();

    /* JADX INFO: renamed from: g */
    public final LinkedHashMap<C4125ai.b, Object> f8121g = new LinkedHashMap<>();

    /* JADX INFO: renamed from: h */
    public final Object f8122h = new Object();

    /* JADX INFO: renamed from: i */
    public ArrayList<String> f8123i = new ArrayList<>();

    public C4126aj(String... strArr) {
        m5744a(strArr);
    }

    /* JADX INFO: renamed from: a */
    public final void m5744a(String... strArr) {
        this.f8118d = System.currentTimeMillis();
        this.f8119e.clear();
        this.f8123i.clear();
        for (String str : strArr) {
            if (str != null) {
                this.f8123i.add(str);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean mo5745a(LinkedHashMap<C4125ai.b, Object> linkedHashMap, C4125ai.b bVar) {
        if (linkedHashMap == null || bVar == null) {
            return false;
        }
        return linkedHashMap.containsKey(bVar);
    }

    /* JADX INFO: renamed from: b */
    public Object mo5746b(LinkedHashMap<C4125ai.b, Object> linkedHashMap, C4125ai.b bVar) {
        if (linkedHashMap == null || bVar == null) {
            return null;
        }
        return linkedHashMap.get(bVar);
    }

    /* JADX INFO: renamed from: c */
    public Object mo5750c(LinkedHashMap<C4125ai.b, Object> linkedHashMap, C4125ai.b bVar) {
        if (linkedHashMap == null || bVar == null) {
            return null;
        }
        return linkedHashMap.remove(bVar);
    }

    /* JADX INFO: renamed from: a */
    public final C4125ai.c m5740a(C4125ai.b bVar) {
        if (!this.f8115a || bVar == null || !m5749b(bVar)) {
            return null;
        }
        m5747b();
        synchronized (this.f8120f) {
            try {
                if (mo5745a(this.f8119e, bVar)) {
                    return new C4125ai.c(mo5746b(this.f8119e, bVar), true);
                }
                synchronized (this.f8122h) {
                    if (mo5745a(this.f8121g, bVar)) {
                        while (!mo5745a(this.f8119e, bVar) && mo5745a(this.f8121g, bVar)) {
                            try {
                                this.f8122h.wait(1000L);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                        }
                    } else {
                        this.f8121g.put(bVar, null);
                    }
                }
                return new C4125ai.c(mo5746b(this.f8119e, bVar), false);
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m5743a(C4125ai.b bVar, Object obj) {
        if (this.f8115a && bVar != null && m5749b(bVar)) {
            m5748b(bVar, obj);
            synchronized (this.f8122h) {
                mo5750c(this.f8121g, bVar);
                this.f8122h.notify();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m5748b(C4125ai.b bVar, Object obj) {
        synchronized (this.f8120f) {
            m5741a();
            m5747b();
            this.f8119e.put(bVar, obj);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m5741a() {
        C4125ai.b next;
        int size = this.f8119e.size();
        if (size <= 0 || size < this.f8117c) {
            return;
        }
        Iterator<C4125ai.b> it = this.f8119e.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (next != null) {
                    break;
                }
            }
        }
        mo5750c(this.f8119e, next);
    }

    /* JADX INFO: renamed from: b */
    public final void m5747b() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if ((jCurrentTimeMillis - this.f8118d) / 1000 > this.f8116b) {
            this.f8119e.clear();
            this.f8118d = jCurrentTimeMillis;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m5749b(C4125ai.b bVar) {
        if (bVar != null && bVar.f8111a != null) {
            for (String str : this.f8123i) {
                if (str != null && bVar.f8111a.contains(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void mo5742a(C4125ai.a aVar) {
        if (aVar != null) {
            this.f8115a = aVar.m5736a();
            this.f8116b = aVar.m5737b();
            this.f8117c = aVar.m5738c();
        }
    }
}
