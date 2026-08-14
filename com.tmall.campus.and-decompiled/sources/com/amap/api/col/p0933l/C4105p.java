package com.amap.api.col.p0933l;

import android.location.Location;
import com.amap.api.maps.LocationSource;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;

/* JADX INFO: renamed from: com.amap.api.col.3l.p */
/* JADX INFO: compiled from: AMapOnLocationChangedListener.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4105p implements LocationSource.OnLocationChangedListener {

    /* JADX INFO: renamed from: a */
    public Location f7909a;

    /* JADX INFO: renamed from: b */
    public IAMapDelegate f7910b;

    public C4105p(IAMapDelegate iAMapDelegate) {
        this.f7910b = iAMapDelegate;
    }

    @Override // com.amap.api.maps.LocationSource.OnLocationChangedListener
    public final void onLocationChanged(Location location) {
        this.f7909a = location;
        try {
            if (this.f7910b.isMyLocationEnabled()) {
                this.f7910b.showMyLocationOverlay(location);
            }
        } catch (Throwable th) {
            C3987gv.m4789b(th, "AMapOnLocationChangedListener", "onLocationChanged");
            th.printStackTrace();
        }
    }
}
