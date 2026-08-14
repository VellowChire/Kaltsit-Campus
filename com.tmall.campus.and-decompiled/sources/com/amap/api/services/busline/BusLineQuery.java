package com.amap.api.services.busline;

/* JADX INFO: loaded from: classes2.dex */
public class BusLineQuery implements Cloneable {

    /* JADX INFO: renamed from: a */
    private String f9373a;

    /* JADX INFO: renamed from: b */
    private String f9374b;

    /* JADX INFO: renamed from: e */
    private SearchType f9377e;

    /* JADX INFO: renamed from: c */
    private int f9375c = 20;

    /* JADX INFO: renamed from: d */
    private int f9376d = 1;

    /* JADX INFO: renamed from: f */
    private String f9378f = "base";

    public enum SearchType {
        BY_LINE_ID,
        BY_LINE_NAME
    }

    public BusLineQuery(String str, SearchType searchType, String str2) {
        this.f9373a = str;
        this.f9377e = searchType;
        this.f9374b = str2;
    }

    public SearchType getCategory() {
        return this.f9377e;
    }

    public String getQueryString() {
        return this.f9373a;
    }

    public void setQueryString(String str) {
        this.f9373a = str;
    }

    public String getCity() {
        return this.f9374b;
    }

    public void setCity(String str) {
        this.f9374b = str;
    }

    public int getPageSize() {
        return this.f9375c;
    }

    public void setPageSize(int i) {
        this.f9375c = i;
    }

    public int getPageNumber() {
        return this.f9376d;
    }

    public void setPageNumber(int i) {
        if (i <= 0) {
            i = 1;
        }
        this.f9376d = i;
    }

    public void setCategory(SearchType searchType) {
        this.f9377e = searchType;
    }

    public String getExtensions() {
        return this.f9378f;
    }

    public void setExtensions(String str) {
        this.f9378f = str;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public BusLineQuery m86952clone() {
        BusLineQuery busLineQuery = new BusLineQuery(this.f9373a, this.f9377e, this.f9374b);
        busLineQuery.setPageNumber(this.f9376d);
        busLineQuery.setPageSize(this.f9375c);
        busLineQuery.setExtensions(this.f9378f);
        return busLineQuery;
    }

    public boolean weakEquals(BusLineQuery busLineQuery) {
        if (this == busLineQuery) {
            return true;
        }
        if (busLineQuery == null) {
            return false;
        }
        if (this.f9373a == null) {
            if (busLineQuery.getQueryString() != null) {
                return false;
            }
        } else if (!busLineQuery.getQueryString().equals(this.f9373a)) {
            return false;
        }
        if (this.f9374b == null) {
            if (busLineQuery.getCity() != null) {
                return false;
            }
        } else if (!busLineQuery.getCity().equals(this.f9374b)) {
            return false;
        }
        return this.f9375c == busLineQuery.getPageSize() && busLineQuery.getCategory().compareTo(this.f9377e) == 0;
    }

    public int hashCode() {
        SearchType searchType = this.f9377e;
        int iHashCode = ((searchType == null ? 0 : searchType.hashCode()) + 31) * 31;
        String str = this.f9374b;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f9376d) * 31) + this.f9375c) * 31;
        String str2 = this.f9373a;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f9378f;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BusLineQuery busLineQuery = (BusLineQuery) obj;
        if (this.f9377e != busLineQuery.f9377e) {
            return false;
        }
        String str = this.f9374b;
        if (str == null) {
            if (busLineQuery.f9374b != null) {
                return false;
            }
        } else if (!str.equals(busLineQuery.f9374b)) {
            return false;
        }
        if (this.f9376d != busLineQuery.f9376d || this.f9375c != busLineQuery.f9375c) {
            return false;
        }
        String str2 = this.f9373a;
        if (str2 == null) {
            if (busLineQuery.f9373a != null) {
                return false;
            }
        } else if (!str2.equals(busLineQuery.f9373a)) {
            return false;
        }
        String str3 = this.f9378f;
        if (str3 == null) {
            if (busLineQuery.f9378f != null) {
                return false;
            }
        } else if (!str3.equals(busLineQuery.f9378f)) {
            return false;
        }
        return true;
    }
}
