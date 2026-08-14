package com.amap.api.services.nearby;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class NearbySearchResult {

    /* JADX INFO: renamed from: a */
    private List<NearbyInfo> f9607a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private int f9608b = 0;

    public List<NearbyInfo> getNearbyInfoList() {
        return this.f9607a;
    }

    public int getTotalNum() {
        return this.f9608b;
    }

    public void setNearbyInfoList(List<NearbyInfo> list) {
        this.f9607a = list;
        this.f9608b = list.size();
    }
}
