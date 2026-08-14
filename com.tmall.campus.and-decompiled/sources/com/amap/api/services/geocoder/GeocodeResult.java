package com.amap.api.services.geocoder;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class GeocodeResult {

    /* JADX INFO: renamed from: a */
    private GeocodeQuery f9540a;

    /* JADX INFO: renamed from: b */
    private List<GeocodeAddress> f9541b;

    public GeocodeResult(GeocodeQuery geocodeQuery, List<GeocodeAddress> list) {
        new ArrayList();
        this.f9540a = geocodeQuery;
        this.f9541b = list;
    }

    public GeocodeQuery getGeocodeQuery() {
        return this.f9540a;
    }

    public void setGeocodeQuery(GeocodeQuery geocodeQuery) {
        this.f9540a = geocodeQuery;
    }

    public List<GeocodeAddress> getGeocodeAddressList() {
        return this.f9541b;
    }

    public void setGeocodeAddressList(List<GeocodeAddress> list) {
        this.f9541b = list;
    }
}
