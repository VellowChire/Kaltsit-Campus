package com.amap.api.services.routepoisearch;

import com.amap.api.col.p094s.C4249j;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.routepoisearch.RoutePOISearch;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class RoutePOISearchQuery implements Cloneable {

    /* JADX INFO: renamed from: a */
    private LatLonPoint f10080a;

    /* JADX INFO: renamed from: b */
    private LatLonPoint f10081b;

    /* JADX INFO: renamed from: c */
    private int f10082c;

    /* JADX INFO: renamed from: d */
    private RoutePOISearch.RoutePOISearchType f10083d;

    /* JADX INFO: renamed from: e */
    private int f10084e;

    /* JADX INFO: renamed from: f */
    private List<LatLonPoint> f10085f;

    /* JADX INFO: renamed from: g */
    private String f10086g;

    public RoutePOISearchQuery(LatLonPoint latLonPoint, LatLonPoint latLonPoint2, int i, RoutePOISearch.RoutePOISearchType routePOISearchType, int i2) {
        this.f10080a = latLonPoint;
        this.f10081b = latLonPoint2;
        this.f10082c = i;
        this.f10083d = routePOISearchType;
        this.f10084e = i2;
    }

    public RoutePOISearchQuery(List<LatLonPoint> list, RoutePOISearch.RoutePOISearchType routePOISearchType, int i) {
        this.f10085f = list;
        this.f10083d = routePOISearchType;
        this.f10084e = i;
    }

    public LatLonPoint getFrom() {
        return this.f10080a;
    }

    public LatLonPoint getTo() {
        return this.f10081b;
    }

    public int getMode() {
        return this.f10082c;
    }

    public RoutePOISearch.RoutePOISearchType getSearchType() {
        return this.f10083d;
    }

    public int getRange() {
        return this.f10084e;
    }

    public List<LatLonPoint> getPolylines() {
        return this.f10085f;
    }

    public void setChannel(String str) {
        this.f10086g = str;
    }

    public String getChannel() {
        return this.f10086g;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public RoutePOISearchQuery m86974clone() {
        try {
            super.clone();
        } catch (CloneNotSupportedException e) {
            C4249j.m6618a(e, "RoutePOISearchQuery", "RoutePOISearchQueryclone");
        }
        List<LatLonPoint> list = this.f10085f;
        if (list != null && list.size() > 0) {
            RoutePOISearchQuery routePOISearchQuery = new RoutePOISearchQuery(this.f10085f, this.f10083d, this.f10084e);
            routePOISearchQuery.setChannel(this.f10086g);
            return routePOISearchQuery;
        }
        RoutePOISearchQuery routePOISearchQuery2 = new RoutePOISearchQuery(this.f10080a, this.f10081b, this.f10082c, this.f10083d, this.f10084e);
        routePOISearchQuery2.setChannel(this.f10086g);
        return routePOISearchQuery2;
    }
}
