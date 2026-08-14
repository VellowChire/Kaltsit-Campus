package com.amap.api.col.p094s;

import com.amap.api.col.p094s.C4125ai;
import com.amap.api.services.core.LatLonPoint;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: com.amap.api.col.s.ak */
/* JADX INFO: compiled from: RequestCacheWorkerCheckDistance.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4127ak extends C4126aj {

    /* JADX INFO: renamed from: a */
    public double f8124a;

    public C4127ak(String... strArr) {
        super(strArr);
        this.f8124a = 0.0d;
    }

    @Override // com.amap.api.col.p094s.C4126aj
    /* JADX INFO: renamed from: a */
    public final boolean mo5745a(LinkedHashMap<C4125ai.b, Object> linkedHashMap, C4125ai.b bVar) {
        String str;
        if (linkedHashMap != null && bVar != null) {
            if (bVar.f8112b == null) {
                return super.mo5745a(linkedHashMap, bVar);
            }
            for (C4125ai.b bVar2 : linkedHashMap.keySet()) {
                if (bVar2 != null && (str = bVar2.f8111a) != null && str.equals(bVar.f8111a)) {
                    Object obj = bVar2.f8112b;
                    if ((obj instanceof a) && ((a) obj).m5752a(bVar.f8112b)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.amap.api.col.p094s.C4126aj
    /* JADX INFO: renamed from: b */
    public final Object mo5746b(LinkedHashMap<C4125ai.b, Object> linkedHashMap, C4125ai.b bVar) {
        String str;
        if (linkedHashMap != null && bVar != null) {
            if (bVar.f8112b == null) {
                return super.mo5746b(linkedHashMap, bVar);
            }
            for (C4125ai.b bVar2 : linkedHashMap.keySet()) {
                if (bVar2 != null && (str = bVar2.f8111a) != null && str.equals(bVar.f8111a)) {
                    Object obj = bVar2.f8112b;
                    if ((obj instanceof a) && ((a) obj).m5752a(bVar.f8112b)) {
                        return linkedHashMap.get(bVar2);
                    }
                }
            }
        }
        return null;
    }

    @Override // com.amap.api.col.p094s.C4126aj
    /* JADX INFO: renamed from: c */
    public final Object mo5750c(LinkedHashMap<C4125ai.b, Object> linkedHashMap, C4125ai.b bVar) {
        C4125ai.b next;
        String str;
        if (linkedHashMap != null && bVar != null) {
            if (bVar.f8112b == null) {
                return super.mo5750c(linkedHashMap, bVar);
            }
            Iterator<C4125ai.b> it = linkedHashMap.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (next != null && (str = next.f8111a) != null && str.equals(bVar.f8111a)) {
                    Object obj = next.f8112b;
                    if ((obj instanceof a) && ((a) obj).m5752a(bVar.f8112b)) {
                        break;
                    }
                }
            }
            if (next != null) {
                return linkedHashMap.remove(next);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final double m5751a() {
        return this.f8124a;
    }

    @Override // com.amap.api.col.p094s.C4126aj
    /* JADX INFO: renamed from: a */
    public final void mo5742a(C4125ai.a aVar) {
        super.mo5742a(aVar);
        if (aVar != null) {
            this.f8124a = aVar.m5739d();
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.ak$a */
    /* JADX INFO: compiled from: RequestCacheWorkerCheckDistance.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public LatLonPoint f8125a;

        /* JADX INFO: renamed from: b */
        public double f8126b;

        public a(double d, double d2, double d3) {
            this.f8125a = null;
            this.f8126b = 0.0d;
            this.f8125a = new LatLonPoint(d, d2);
            this.f8126b = d3;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m5752a(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                LatLonPoint latLonPoint = this.f8125a;
                a aVar = (a) obj;
                if (latLonPoint == aVar.f8125a) {
                    return true;
                }
                if (latLonPoint != null && C4249j.m6611a(latLonPoint, r3) <= aVar.f8126b) {
                    return true;
                }
            }
            return false;
        }
    }
}
