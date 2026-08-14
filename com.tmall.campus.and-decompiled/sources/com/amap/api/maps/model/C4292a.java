package com.amap.api.maps.model;

import com.amap.api.col.p0933l.C3892dg;
import com.autonavi.amap.mapcore.DPoint;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.amap.api.maps.model.a */
/* JADX INFO: compiled from: PointQuadTree.java */
/* JADX INFO: loaded from: classes2.dex */
final class C4292a {

    /* JADX INFO: renamed from: a */
    private final C3892dg f9253a;

    /* JADX INFO: renamed from: b */
    private final int f9254b;

    /* JADX INFO: renamed from: c */
    private List<WeightedLatLng> f9255c;

    /* JADX INFO: renamed from: d */
    private List<C4292a> f9256d;

    public C4292a(C3892dg c3892dg) {
        this(c3892dg, 0);
    }

    private C4292a(double d, double d2, double d3, double d4, int i) {
        this(new C3892dg(d, d2, d3, d4), i);
    }

    private C4292a(C3892dg c3892dg, int i) {
        this.f9256d = null;
        this.f9253a = c3892dg;
        this.f9254b = i;
    }

    /* JADX INFO: renamed from: a */
    public final void m6924a(WeightedLatLng weightedLatLng) {
        DPoint point = weightedLatLng.getPoint();
        if (this.f9253a.m3835a(point.f20472x, point.f20473y)) {
            m6921a(point.f20472x, point.f20473y, weightedLatLng);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m6921a(double d, double d2, WeightedLatLng weightedLatLng) {
        List<C4292a> list = this.f9256d;
        if (list != null) {
            C3892dg c3892dg = this.f9253a;
            if (d2 < c3892dg.f6276f) {
                if (d < c3892dg.f6275e) {
                    list.get(0).m6921a(d, d2, weightedLatLng);
                    return;
                } else {
                    list.get(1).m6921a(d, d2, weightedLatLng);
                    return;
                }
            }
            if (d < c3892dg.f6275e) {
                list.get(2).m6921a(d, d2, weightedLatLng);
                return;
            } else {
                list.get(3).m6921a(d, d2, weightedLatLng);
                return;
            }
        }
        if (this.f9255c == null) {
            this.f9255c = new ArrayList();
        }
        this.f9255c.add(weightedLatLng);
        if (this.f9255c.size() <= 50 || this.f9254b >= 40) {
            return;
        }
        m6920a();
    }

    /* JADX INFO: renamed from: a */
    private void m6920a() {
        ArrayList arrayList = new ArrayList(4);
        this.f9256d = arrayList;
        C3892dg c3892dg = this.f9253a;
        arrayList.add(new C4292a(c3892dg.f6271a, c3892dg.f6275e, c3892dg.f6272b, c3892dg.f6276f, this.f9254b + 1));
        List<C4292a> list = this.f9256d;
        C3892dg c3892dg2 = this.f9253a;
        list.add(new C4292a(c3892dg2.f6275e, c3892dg2.f6273c, c3892dg2.f6272b, c3892dg2.f6276f, this.f9254b + 1));
        List<C4292a> list2 = this.f9256d;
        C3892dg c3892dg3 = this.f9253a;
        list2.add(new C4292a(c3892dg3.f6271a, c3892dg3.f6275e, c3892dg3.f6276f, c3892dg3.f6274d, this.f9254b + 1));
        List<C4292a> list3 = this.f9256d;
        C3892dg c3892dg4 = this.f9253a;
        list3.add(new C4292a(c3892dg4.f6275e, c3892dg4.f6273c, c3892dg4.f6276f, c3892dg4.f6274d, this.f9254b + 1));
        List<WeightedLatLng> list4 = this.f9255c;
        this.f9255c = null;
        for (WeightedLatLng weightedLatLng : list4) {
            m6921a(weightedLatLng.getPoint().f20472x, weightedLatLng.getPoint().f20473y, weightedLatLng);
        }
    }

    /* JADX INFO: renamed from: a */
    public final Collection<WeightedLatLng> m6923a(C3892dg c3892dg) {
        ArrayList arrayList = new ArrayList();
        m6922a(c3892dg, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private void m6922a(C3892dg c3892dg, Collection<WeightedLatLng> collection) {
        if (this.f9253a.m3837a(c3892dg)) {
            List<C4292a> list = this.f9256d;
            if (list != null) {
                Iterator<C4292a> it = list.iterator();
                while (it.hasNext()) {
                    it.next().m6922a(c3892dg, collection);
                }
            } else if (this.f9255c != null) {
                if (c3892dg.m3839b(this.f9253a)) {
                    collection.addAll(this.f9255c);
                    return;
                }
                for (WeightedLatLng weightedLatLng : this.f9255c) {
                    if (c3892dg.m3838a(weightedLatLng.getPoint())) {
                        collection.add(weightedLatLng);
                    }
                }
            }
        }
    }
}
