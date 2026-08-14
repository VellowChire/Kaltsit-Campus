package com.amap.api.services.cloud;

import com.amap.api.services.cloud.CloudSearch;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class CloudResult {

    /* JADX INFO: renamed from: a */
    private int f9411a;

    /* JADX INFO: renamed from: b */
    private ArrayList<CloudItem> f9412b;

    /* JADX INFO: renamed from: c */
    private int f9413c;

    /* JADX INFO: renamed from: d */
    private int f9414d;

    /* JADX INFO: renamed from: e */
    private CloudSearch.Query f9415e;

    /* JADX INFO: renamed from: f */
    private CloudSearch.SearchBound f9416f;

    public static CloudResult createPagedResult(CloudSearch.Query query, int i, CloudSearch.SearchBound searchBound, int i2, ArrayList<CloudItem> arrayList) {
        return new CloudResult(query, i, searchBound, i2, arrayList);
    }

    private CloudResult(CloudSearch.Query query, int i, CloudSearch.SearchBound searchBound, int i2, ArrayList<CloudItem> arrayList) {
        this.f9415e = query;
        this.f9413c = i;
        this.f9414d = i2;
        this.f9411a = m6986a(i);
        this.f9412b = arrayList;
        this.f9416f = searchBound;
    }

    public final int getPageCount() {
        return this.f9411a;
    }

    public final CloudSearch.Query getQuery() {
        return this.f9415e;
    }

    public final CloudSearch.SearchBound getBound() {
        return this.f9416f;
    }

    public final ArrayList<CloudItem> getClouds() {
        return this.f9412b;
    }

    public final int getTotalCount() {
        return this.f9413c;
    }

    /* JADX INFO: renamed from: a */
    private int m6986a(int i) {
        return ((i + r0) - 1) / this.f9414d;
    }
}
