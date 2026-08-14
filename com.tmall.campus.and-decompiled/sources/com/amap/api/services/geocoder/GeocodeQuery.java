package com.amap.api.services.geocoder;

/* JADX INFO: loaded from: classes2.dex */
public class GeocodeQuery {

    /* JADX INFO: renamed from: a */
    private String f9537a;

    /* JADX INFO: renamed from: b */
    private String f9538b;

    /* JADX INFO: renamed from: c */
    private String f9539c;

    public GeocodeQuery(String str, String str2) {
        this.f9537a = str;
        this.f9538b = str2;
    }

    public String getLocationName() {
        return this.f9537a;
    }

    public void setLocationName(String str) {
        this.f9537a = str;
    }

    public String getCity() {
        return this.f9538b;
    }

    public void setCity(String str) {
        this.f9538b = str;
    }

    public String getCountry() {
        return this.f9539c;
    }

    public void setCountry(String str) {
        this.f9539c = str;
    }

    public int hashCode() {
        String str = this.f9538b;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        String str2 = this.f9537a;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        GeocodeQuery geocodeQuery = (GeocodeQuery) obj;
        String str = this.f9538b;
        if (str == null) {
            if (geocodeQuery.f9538b != null) {
                return false;
            }
        } else if (!str.equals(geocodeQuery.f9538b)) {
            return false;
        }
        String str2 = this.f9537a;
        if (str2 == null) {
            if (geocodeQuery.f9537a != null) {
                return false;
            }
        } else if (!str2.equals(geocodeQuery.f9537a)) {
            return false;
        }
        return true;
    }
}
