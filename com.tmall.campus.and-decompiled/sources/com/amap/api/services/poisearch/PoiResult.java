package com.amap.api.services.poisearch;

import com.amap.api.services.core.PoiItem;
import com.amap.api.services.core.SuggestionCity;
import com.amap.api.services.poisearch.PoiSearch;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class PoiResult {

    /* JADX INFO: renamed from: a */
    private int f9637a;

    /* JADX INFO: renamed from: b */
    private ArrayList<PoiItem> f9638b;

    /* JADX INFO: renamed from: c */
    private PoiSearch.Query f9639c;

    /* JADX INFO: renamed from: d */
    private PoiSearch.SearchBound f9640d;

    /* JADX INFO: renamed from: e */
    private List<String> f9641e;

    /* JADX INFO: renamed from: f */
    private List<SuggestionCity> f9642f;

    /* JADX INFO: renamed from: g */
    private int f9643g;

    public static PoiResult createPagedResult(PoiSearch.Query query, PoiSearch.SearchBound searchBound, List<String> list, List<SuggestionCity> list2, int i, int i2, ArrayList<PoiItem> arrayList) {
        return new PoiResult(query, searchBound, list, list2, i, i2, arrayList);
    }

    private PoiResult(PoiSearch.Query query, PoiSearch.SearchBound searchBound, List<String> list, List<SuggestionCity> list2, int i, int i2, ArrayList<PoiItem> arrayList) {
        this.f9638b = new ArrayList<>();
        this.f9639c = query;
        this.f9640d = searchBound;
        this.f9641e = list;
        this.f9642f = list2;
        this.f9643g = i;
        this.f9637a = m7031a(i2);
        this.f9638b = arrayList;
    }

    public final int getPageCount() {
        return this.f9637a;
    }

    public final PoiSearch.Query getQuery() {
        return this.f9639c;
    }

    public final PoiSearch.SearchBound getBound() {
        return this.f9640d;
    }

    public final ArrayList<PoiItem> getPois() {
        return this.f9638b;
    }

    public final List<String> getSearchSuggestionKeywords() {
        return this.f9641e;
    }

    public final List<SuggestionCity> getSearchSuggestionCitys() {
        return this.f9642f;
    }

    /* JADX INFO: renamed from: a */
    private int m7031a(int i) {
        return ((i + r0) - 1) / this.f9643g;
    }
}
