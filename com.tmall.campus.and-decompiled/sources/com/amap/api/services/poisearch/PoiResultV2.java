package com.amap.api.services.poisearch;

import com.amap.api.services.core.PoiItemV2;
import com.amap.api.services.poisearch.PoiSearchV2;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class PoiResultV2 {

    /* JADX INFO: renamed from: a */
    private int f9644a;

    /* JADX INFO: renamed from: b */
    private ArrayList<PoiItemV2> f9645b;

    /* JADX INFO: renamed from: c */
    private PoiSearchV2.Query f9646c;

    /* JADX INFO: renamed from: d */
    private PoiSearchV2.SearchBound f9647d;

    public static PoiResultV2 createPagedResult(PoiSearchV2.Query query, PoiSearchV2.SearchBound searchBound, int i, ArrayList<PoiItemV2> arrayList) {
        return new PoiResultV2(query, searchBound, i, arrayList);
    }

    private PoiResultV2(PoiSearchV2.Query query, PoiSearchV2.SearchBound searchBound, int i, ArrayList<PoiItemV2> arrayList) {
        new ArrayList();
        this.f9646c = query;
        this.f9647d = searchBound;
        this.f9644a = i;
        this.f9645b = arrayList;
    }

    public int getCount() {
        return this.f9644a;
    }

    public PoiSearchV2.Query getQuery() {
        return this.f9646c;
    }

    public PoiSearchV2.SearchBound getBound() {
        return this.f9647d;
    }

    public ArrayList<PoiItemV2> getPois() {
        return this.f9645b;
    }
}
