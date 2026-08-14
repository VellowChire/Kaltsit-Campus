package com.amap.api.services.routepoisearch;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class RoutePOISearchResult {

    /* JADX INFO: renamed from: a */
    private List<RoutePOIItem> f10087a;

    /* JADX INFO: renamed from: b */
    private RoutePOISearchQuery f10088b;

    public RoutePOISearchResult(ArrayList<RoutePOIItem> arrayList, RoutePOISearchQuery routePOISearchQuery) {
        new ArrayList();
        this.f10087a = arrayList;
        this.f10088b = routePOISearchQuery;
    }

    public List<RoutePOIItem> getRoutePois() {
        return this.f10087a;
    }

    public RoutePOISearchQuery getQuery() {
        return this.f10088b;
    }
}
