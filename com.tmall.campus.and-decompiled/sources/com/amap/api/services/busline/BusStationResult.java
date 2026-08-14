package com.amap.api.services.busline;

import com.amap.api.services.core.SuggestionCity;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class BusStationResult {

    /* JADX INFO: renamed from: a */
    private int f9396a;

    /* JADX INFO: renamed from: b */
    private ArrayList<BusStationItem> f9397b;

    /* JADX INFO: renamed from: c */
    private BusStationQuery f9398c;

    /* JADX INFO: renamed from: d */
    private List<String> f9399d;

    /* JADX INFO: renamed from: e */
    private List<SuggestionCity> f9400e;

    public static BusStationResult createPagedResult(BusStationQuery busStationQuery, int i, List<SuggestionCity> list, List<String> list2, ArrayList<BusStationItem> arrayList) {
        return new BusStationResult(busStationQuery, i, list, list2, arrayList);
    }

    private BusStationResult(BusStationQuery busStationQuery, int i, List<SuggestionCity> list, List<String> list2, ArrayList<BusStationItem> arrayList) {
        this.f9397b = new ArrayList<>();
        this.f9399d = new ArrayList();
        this.f9400e = new ArrayList();
        this.f9398c = busStationQuery;
        this.f9396a = m6979a(i);
        this.f9400e = list;
        this.f9399d = list2;
        this.f9397b = arrayList;
    }

    /* JADX INFO: renamed from: a */
    private int m6979a(int i) {
        int pageSize = ((i + r0) - 1) / this.f9398c.getPageSize();
        if (pageSize > 30) {
            return 30;
        }
        return pageSize;
    }

    public final int getPageCount() {
        return this.f9396a;
    }

    public final BusStationQuery getQuery() {
        return this.f9398c;
    }

    public final List<String> getSearchSuggestionKeywords() {
        return this.f9399d;
    }

    public final List<SuggestionCity> getSearchSuggestionCities() {
        return this.f9400e;
    }

    public final List<BusStationItem> getBusStations() {
        return this.f9397b;
    }
}
