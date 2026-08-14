package com.amap.api.services.geocoder;

/* JADX INFO: loaded from: classes2.dex */
public class RegeocodeResult {

    /* JADX INFO: renamed from: a */
    private RegeocodeQuery f9567a;

    /* JADX INFO: renamed from: b */
    private RegeocodeAddress f9568b;

    public RegeocodeResult(RegeocodeQuery regeocodeQuery, RegeocodeAddress regeocodeAddress) {
        this.f9567a = regeocodeQuery;
        this.f9568b = regeocodeAddress;
    }

    public RegeocodeQuery getRegeocodeQuery() {
        return this.f9567a;
    }

    public void setRegeocodeQuery(RegeocodeQuery regeocodeQuery) {
        this.f9567a = regeocodeQuery;
    }

    public RegeocodeAddress getRegeocodeAddress() {
        return this.f9568b;
    }

    public void setRegeocodeAddress(RegeocodeAddress regeocodeAddress) {
        this.f9568b = regeocodeAddress;
    }
}
