package com.amap.api.col.p094s;

import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.route.RouteSearch;
import com.amap.api.services.route.RouteSearchV2;
import java.util.List;

/* JADX INFO: renamed from: com.amap.api.col.s.al */
/* JADX INFO: compiled from: RequestConfig.java */
/* JADX INFO: loaded from: classes2.dex */
public class C4128al {

    /* JADX INFO: renamed from: r */
    public static volatile C4128al f8127r;

    /* JADX INFO: renamed from: a */
    public boolean f8128a = true;

    /* JADX INFO: renamed from: b */
    public boolean f8129b = true;

    /* JADX INFO: renamed from: c */
    public boolean f8130c = true;

    /* JADX INFO: renamed from: d */
    public boolean f8131d = true;

    /* JADX INFO: renamed from: e */
    public boolean f8132e = true;

    /* JADX INFO: renamed from: f */
    public boolean f8133f = true;

    /* JADX INFO: renamed from: g */
    public boolean f8134g = true;

    /* JADX INFO: renamed from: h */
    public int f8135h = 25;

    /* JADX INFO: renamed from: i */
    public int f8136i = 100;

    /* JADX INFO: renamed from: j */
    public int f8137j = 100;

    /* JADX INFO: renamed from: k */
    public int f8138k = 100;

    /* JADX INFO: renamed from: l */
    public int f8139l = 6;

    /* JADX INFO: renamed from: m */
    public int f8140m = 100;

    /* JADX INFO: renamed from: n */
    public int f8141n = 5000;

    /* JADX INFO: renamed from: o */
    public int f8142o = AMapException.CODE_AMAP_SERVICE_INVALID_PARAMS;

    /* JADX INFO: renamed from: p */
    public int f8143p = 100000000;

    /* JADX INFO: renamed from: q */
    public int f8144q = 16;

    /* JADX INFO: renamed from: a */
    public static C4128al m5753a() {
        if (f8127r == null) {
            synchronized (C4128al.class) {
                try {
                    if (f8127r == null) {
                        f8127r = new C4128al();
                    }
                } finally {
                }
            }
        }
        return f8127r;
    }

    /* JADX INFO: renamed from: a */
    public final void m5761a(boolean z) {
        this.f8128a = z;
    }

    /* JADX INFO: renamed from: b */
    public final void m5765b(boolean z) {
        this.f8130c = z;
    }

    /* JADX INFO: renamed from: c */
    public final void m5768c(boolean z) {
        this.f8131d = z;
    }

    /* JADX INFO: renamed from: d */
    public final void m5770d(boolean z) {
        this.f8132e = z;
    }

    /* JADX INFO: renamed from: e */
    public final void m5772e(boolean z) {
        this.f8133f = z;
    }

    /* JADX INFO: renamed from: f */
    public final void m5774f(boolean z) {
        this.f8134g = z;
    }

    /* JADX INFO: renamed from: g */
    public final void m5776g(boolean z) {
        this.f8129b = z;
    }

    /* JADX INFO: renamed from: a */
    public final void m5755a(int i) {
        this.f8135h = i;
    }

    /* JADX INFO: renamed from: b */
    public final void m5762b(int i) {
        this.f8136i = i;
    }

    /* JADX INFO: renamed from: c */
    public final void m5766c(int i) {
        this.f8137j = i;
    }

    /* JADX INFO: renamed from: d */
    public final void m5769d(int i) {
        this.f8138k = i;
    }

    /* JADX INFO: renamed from: e */
    public final void m5771e(int i) {
        this.f8139l = i;
    }

    /* JADX INFO: renamed from: f */
    public final void m5773f(int i) {
        this.f8140m = i;
    }

    /* JADX INFO: renamed from: g */
    public final void m5775g(int i) {
        this.f8141n = i;
    }

    /* JADX INFO: renamed from: h */
    public final void m5777h(int i) {
        this.f8142o = i;
    }

    /* JADX INFO: renamed from: i */
    public final void m5778i(int i) {
        this.f8143p = i;
    }

    /* JADX INFO: renamed from: j */
    public final void m5779j(int i) {
        this.f8144q = i;
    }

    /* JADX INFO: renamed from: a */
    public final void m5757a(RouteSearch.FromAndTo fromAndTo, List<LatLonPoint> list) throws AMapException {
        double dM6611a;
        if (!this.f8130c || fromAndTo == null || fromAndTo.getFrom() == null || fromAndTo.getTo() == null) {
            return;
        }
        if (list != null && list.size() != 0) {
            LatLonPoint from = fromAndTo.getFrom();
            LatLonPoint to = fromAndTo.getTo();
            double dM6611a2 = 0.0d;
            for (LatLonPoint latLonPoint : list) {
                dM6611a2 += (double) C4249j.m6611a(from, latLonPoint);
                from = latLonPoint;
            }
            dM6611a = dM6611a2 + ((double) C4249j.m6611a(from, to));
        } else {
            dM6611a = C4249j.m6611a(fromAndTo.getFrom(), fromAndTo.getTo());
        }
        if (this.f8141n < dM6611a / 1000.0d) {
            throw new AMapException(AMapException.AMAP_OVER_DIRECTION_RANGE);
        }
    }

    /* JADX INFO: renamed from: k */
    public final int m5780k(int i) {
        int i2;
        return (this.f8131d && (i2 = this.f8140m) < i) ? i2 : i;
    }

    /* JADX INFO: renamed from: l */
    public final int m5781l(int i) {
        int i2;
        return (this.f8131d && (i2 = this.f8135h) < i) ? i2 : i;
    }

    /* JADX INFO: renamed from: a */
    public final void m5756a(RouteSearch.FromAndTo fromAndTo) throws AMapException {
        if (!this.f8132e || fromAndTo == null || fromAndTo.getFrom() == null || fromAndTo.getTo() == null) {
            return;
        }
        if (this.f8142o < ((double) C4249j.m6611a(fromAndTo.getFrom(), fromAndTo.getTo())) / 1000.0d) {
            throw new AMapException(AMapException.AMAP_OVER_DIRECTION_RANGE);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m5758a(RouteSearchV2.FromAndTo fromAndTo) throws AMapException {
        if (!this.f8132e || fromAndTo == null || fromAndTo.getFrom() == null || fromAndTo.getTo() == null) {
            return;
        }
        if (this.f8142o < ((double) C4249j.m6611a(fromAndTo.getFrom(), fromAndTo.getTo())) / 1000.0d) {
            throw new AMapException(AMapException.AMAP_OVER_DIRECTION_RANGE);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m5763b(RouteSearch.FromAndTo fromAndTo) throws AMapException {
        if (!this.f8133f || fromAndTo == null || fromAndTo.getFrom() == null || fromAndTo.getTo() == null) {
            return;
        }
        if (this.f8138k < ((double) C4249j.m6611a(fromAndTo.getFrom(), fromAndTo.getTo())) / 1000.0d) {
            throw new AMapException(AMapException.AMAP_OVER_DIRECTION_RANGE);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m5764b(RouteSearchV2.FromAndTo fromAndTo) throws AMapException {
        if (!this.f8133f || fromAndTo == null || fromAndTo.getFrom() == null || fromAndTo.getTo() == null) {
            return;
        }
        if (this.f8138k < ((double) C4249j.m6611a(fromAndTo.getFrom(), fromAndTo.getTo())) / 1000.0d) {
            throw new AMapException(AMapException.AMAP_OVER_DIRECTION_RANGE);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m5760a(List<LatLonPoint> list) throws AMapException {
        if (this.f8134g && list != null) {
            if (this.f8139l < list.size()) {
                throw new AMapException(AMapException.AMAP_CLIENT_OVER_PASSBY_MAX_COUNT_EXCEPTION);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m5754b(List<LatLonPoint> list) throws AMapException {
        if (list != null && 16 < list.size()) {
            throw new AMapException(AMapException.AMAP_CLIENT_OVER_PASSBY_MAX_COUNT_EXCEPTION);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m5767c(List<List<LatLonPoint>> list) throws AMapException {
        if (this.f8128a && list != null) {
            if (this.f8137j < list.size()) {
                throw new AMapException(AMapException.AMAP_CLIENT_OVER_PASSAREA_MAX_COUNT_EXCEPTION);
            }
            for (List<LatLonPoint> list2 : list) {
                double dM6620b = C4249j.m6620b(list2);
                if (this.f8144q < list2.size()) {
                    throw new AMapException(AMapException.AMAP_CLIENT_OVER_PASSAREA_ITEM_POINT_COUNT_EXCEPTION);
                }
                if (this.f8143p < dM6620b) {
                    throw new AMapException(AMapException.AMAP_CLIENT_OVER_PASSAREA_MAX_AREA_EXCEPTION);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m5759a(String str) throws AMapException {
        if (str != null && this.f8129b && str.length() > this.f8136i) {
            throw new AMapException(AMapException.AMAP_CLIENT_OVER_KEYWORD_LEN_MAX_COUNT_EXCEPTION);
        }
    }
}
