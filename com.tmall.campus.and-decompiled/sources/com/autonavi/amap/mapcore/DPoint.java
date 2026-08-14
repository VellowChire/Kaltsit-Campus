package com.autonavi.amap.mapcore;

import com.autonavi.p229ae.gmap.maploader.Pools;

/* JADX INFO: loaded from: classes2.dex */
public class DPoint {
    private static final Pools.SynchronizedPool<DPoint> M_POOL = new Pools.SynchronizedPool<>(32);

    /* JADX INFO: renamed from: x */
    public double f20472x;

    /* JADX INFO: renamed from: y */
    public double f20473y;

    public static DPoint obtain() {
        DPoint dPointAcquire = M_POOL.acquire();
        if (dPointAcquire == null) {
            return new DPoint();
        }
        dPointAcquire.set(0.0d, 0.0d);
        return dPointAcquire;
    }

    public static DPoint obtain(double d, double d2) {
        DPoint dPointAcquire = M_POOL.acquire();
        if (dPointAcquire == null) {
            return new DPoint(d, d2);
        }
        dPointAcquire.set(d, d2);
        return dPointAcquire;
    }

    public void recycle() {
        M_POOL.release(this);
    }

    public DPoint() {
    }

    public DPoint(double d, double d2) {
        this.f20472x = d;
        this.f20473y = d2;
    }

    private void set(double d, double d2) {
        this.f20472x = d;
        this.f20473y = d2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DPoint)) {
            return false;
        }
        DPoint dPoint = (DPoint) obj;
        return Double.doubleToLongBits(this.f20472x) == Double.doubleToLongBits(dPoint.f20472x) && Double.doubleToLongBits(this.f20473y) == Double.doubleToLongBits(dPoint.f20473y);
    }
}
