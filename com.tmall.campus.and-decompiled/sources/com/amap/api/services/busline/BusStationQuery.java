package com.amap.api.services.busline;

import com.amap.api.col.p094s.C4249j;

/* JADX INFO: loaded from: classes2.dex */
public class BusStationQuery implements Cloneable {

    /* JADX INFO: renamed from: a */
    private String f9392a;

    /* JADX INFO: renamed from: b */
    private String f9393b;

    /* JADX INFO: renamed from: c */
    private int f9394c = 20;

    /* JADX INFO: renamed from: d */
    private int f9395d = 1;

    public BusStationQuery(String str, String str2) {
        this.f9392a = str;
        this.f9393b = str2;
        if (m6978a()) {
            return;
        }
        new IllegalArgumentException("Empty query").printStackTrace();
    }

    /* JADX INFO: renamed from: a */
    private boolean m6978a() {
        return !C4249j.m6619a(this.f9392a);
    }

    public String getQueryString() {
        return this.f9392a;
    }

    public String getCity() {
        return this.f9393b;
    }

    public int getPageSize() {
        return this.f9394c;
    }

    public int getPageNumber() {
        return this.f9395d;
    }

    public void setQueryString(String str) {
        this.f9392a = str;
    }

    public void setCity(String str) {
        this.f9393b = str;
    }

    public void setPageSize(int i) {
        this.f9394c = i;
    }

    public void setPageNumber(int i) {
        if (i <= 0) {
            i = 1;
        }
        this.f9395d = i;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public BusStationQuery m86953clone() {
        BusStationQuery busStationQuery = new BusStationQuery(this.f9392a, this.f9393b);
        busStationQuery.setPageNumber(this.f9395d);
        busStationQuery.setPageSize(this.f9394c);
        return busStationQuery;
    }

    public int hashCode() {
        String str = this.f9393b;
        int iHashCode = ((((((str == null ? 0 : str.hashCode()) + 31) * 31) + this.f9395d) * 31) + this.f9394c) * 31;
        String str2 = this.f9392a;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BusStationQuery busStationQuery = (BusStationQuery) obj;
        String str = this.f9393b;
        if (str == null) {
            if (busStationQuery.f9393b != null) {
                return false;
            }
        } else if (!str.equals(busStationQuery.f9393b)) {
            return false;
        }
        if (this.f9395d != busStationQuery.f9395d || this.f9394c != busStationQuery.f9394c) {
            return false;
        }
        String str2 = this.f9392a;
        if (str2 == null) {
            if (busStationQuery.f9392a != null) {
                return false;
            }
        } else if (!str2.equals(busStationQuery.f9392a)) {
            return false;
        }
        return true;
    }

    public boolean weakEquals(BusStationQuery busStationQuery) {
        if (this == busStationQuery) {
            return true;
        }
        if (busStationQuery == null) {
            return false;
        }
        String str = this.f9393b;
        if (str == null) {
            if (busStationQuery.f9393b != null) {
                return false;
            }
        } else if (!str.equals(busStationQuery.f9393b)) {
            return false;
        }
        if (this.f9394c != busStationQuery.f9394c) {
            return false;
        }
        String str2 = this.f9392a;
        if (str2 == null) {
            if (busStationQuery.f9392a != null) {
                return false;
            }
        } else if (!str2.equals(busStationQuery.f9392a)) {
            return false;
        }
        return true;
    }
}
