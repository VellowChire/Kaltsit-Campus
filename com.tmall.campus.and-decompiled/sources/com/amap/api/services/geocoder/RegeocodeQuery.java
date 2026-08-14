package com.amap.api.services.geocoder;

import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: loaded from: classes2.dex */
public class RegeocodeQuery {

    /* JADX INFO: renamed from: a */
    private LatLonPoint f9561a;

    /* JADX INFO: renamed from: b */
    private float f9562b;

    /* JADX INFO: renamed from: c */
    private String f9563c = GeocodeSearch.AMAP;

    /* JADX INFO: renamed from: d */
    private String f9564d = "";

    /* JADX INFO: renamed from: e */
    private String f9565e = "distance";

    /* JADX INFO: renamed from: f */
    private String f9566f = "base";

    public RegeocodeQuery(LatLonPoint latLonPoint, float f, String str) {
        this.f9561a = latLonPoint;
        this.f9562b = f;
        setLatLonType(str);
    }

    public LatLonPoint getPoint() {
        return this.f9561a;
    }

    public void setPoint(LatLonPoint latLonPoint) {
        this.f9561a = latLonPoint;
    }

    public float getRadius() {
        return this.f9562b;
    }

    public void setRadius(float f) {
        this.f9562b = f;
    }

    public String getLatLonType() {
        return this.f9563c;
    }

    public void setLatLonType(String str) {
        if (str != null) {
            if (str.equals(GeocodeSearch.AMAP) || str.equals(GeocodeSearch.GPS)) {
                this.f9563c = str;
            }
        }
    }

    public String getPoiType() {
        return this.f9564d;
    }

    public void setPoiType(String str) {
        this.f9564d = str;
    }

    public String getMode() {
        return this.f9565e;
    }

    public void setMode(String str) {
        this.f9565e = str;
    }

    public String getExtensions() {
        return this.f9566f;
    }

    public void setExtensions(String str) {
        this.f9566f = str;
    }

    public int hashCode() {
        String str = this.f9563c;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        LatLonPoint latLonPoint = this.f9561a;
        return ((iHashCode + (latLonPoint != null ? latLonPoint.hashCode() : 0)) * 31) + Float.floatToIntBits(this.f9562b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RegeocodeQuery regeocodeQuery = (RegeocodeQuery) obj;
        String str = this.f9563c;
        if (str == null) {
            if (regeocodeQuery.f9563c != null) {
                return false;
            }
        } else if (!str.equals(regeocodeQuery.f9563c)) {
            return false;
        }
        LatLonPoint latLonPoint = this.f9561a;
        if (latLonPoint == null) {
            if (regeocodeQuery.f9561a != null) {
                return false;
            }
        } else if (!latLonPoint.equals(regeocodeQuery.f9561a)) {
            return false;
        }
        if (Float.floatToIntBits(this.f9562b) != Float.floatToIntBits(regeocodeQuery.f9562b) || !this.f9565e.equals(regeocodeQuery.f9565e)) {
            return false;
        }
        String str2 = this.f9566f;
        if (str2 == null) {
            if (regeocodeQuery.f9566f != null) {
                return false;
            }
        } else if (!str2.equals(regeocodeQuery.f9566f)) {
            return false;
        }
        return true;
    }
}
