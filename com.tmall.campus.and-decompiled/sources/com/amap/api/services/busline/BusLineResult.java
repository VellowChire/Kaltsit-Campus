package com.amap.api.services.busline;

import com.amap.api.services.core.SuggestionCity;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class BusLineResult {

    /* JADX INFO: renamed from: a */
    private int f9380a;

    /* JADX INFO: renamed from: b */
    private ArrayList<BusLineItem> f9381b;

    /* JADX INFO: renamed from: c */
    private BusLineQuery f9382c;

    /* JADX INFO: renamed from: d */
    private List<String> f9383d;

    /* JADX INFO: renamed from: e */
    private List<SuggestionCity> f9384e;

    public static BusLineResult createPagedResult(BusLineQuery busLineQuery, int i, List<SuggestionCity> list, List<String> list2, ArrayList<BusLineItem> arrayList) {
        return new BusLineResult(busLineQuery, i, list, list2, arrayList);
    }

    private BusLineResult(BusLineQuery busLineQuery, int i, List<SuggestionCity> list, List<String> list2, ArrayList<BusLineItem> arrayList) {
        this.f9381b = new ArrayList<>();
        this.f9383d = new ArrayList();
        this.f9384e = new ArrayList();
        this.f9382c = busLineQuery;
        this.f9380a = m6975a(i);
        this.f9384e = list;
        this.f9383d = list2;
        this.f9381b = arrayList;
    }

    /* JADX INFO: renamed from: a */
    private int m6975a(int i) {
        int pageSize = ((i + r0) - 1) / this.f9382c.getPageSize();
        if (pageSize > 30) {
            return 30;
        }
        return pageSize;
    }

    public final int getPageCount() {
        return this.f9380a;
    }

    public final BusLineQuery getQuery() {
        return this.f9382c;
    }

    public final List<String> getSearchSuggestionKeywords() {
        return this.f9383d;
    }

    public final List<SuggestionCity> getSearchSuggestionCities() {
        return this.f9384e;
    }

    public final List<BusLineItem> getBusLines() {
        return this.f9381b;
    }
}
