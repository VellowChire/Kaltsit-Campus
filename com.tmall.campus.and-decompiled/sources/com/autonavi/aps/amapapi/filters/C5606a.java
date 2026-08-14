package com.autonavi.aps.amapapi.filters;

import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.autonavi.aps.amapapi.model.C5607a;
import com.autonavi.aps.amapapi.utils.C5627a;
import com.autonavi.aps.amapapi.utils.C5635i;

/* JADX INFO: renamed from: com.autonavi.aps.amapapi.filters.a */
/* JADX INFO: compiled from: LocFilter.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C5606a {

    /* JADX INFO: renamed from: a */
    C5607a f20563a = null;

    /* JADX INFO: renamed from: b */
    long f20564b = 0;

    /* JADX INFO: renamed from: c */
    long f20565c = 0;

    /* JADX INFO: renamed from: h */
    private boolean f20570h = true;

    /* JADX INFO: renamed from: d */
    int f20566d = 0;

    /* JADX INFO: renamed from: e */
    long f20567e = 0;

    /* JADX INFO: renamed from: f */
    AMapLocation f20568f = null;

    /* JADX INFO: renamed from: g */
    long f20569g = 0;

    /* JADX INFO: renamed from: a */
    public final void m17329a() {
        this.f20563a = null;
        this.f20564b = 0L;
        this.f20565c = 0L;
        this.f20568f = null;
        this.f20569g = 0L;
    }

    /* JADX INFO: renamed from: a */
    public final C5607a m17328a(C5607a c5607a) {
        if (C5635i.m17762b() - this.f20567e > 30000) {
            this.f20563a = c5607a;
            this.f20567e = C5635i.m17762b();
            return this.f20563a;
        }
        this.f20567e = C5635i.m17762b();
        if (!C5635i.m17752a(this.f20563a) || !C5635i.m17752a(c5607a)) {
            this.f20564b = C5635i.m17762b();
            this.f20563a = c5607a;
            return c5607a;
        }
        if (c5607a.getTime() == this.f20563a.getTime() && c5607a.getAccuracy() < 300.0f) {
            return c5607a;
        }
        if (GeocodeSearch.GPS.equals(c5607a.getProvider())) {
            this.f20564b = C5635i.m17762b();
            this.f20563a = c5607a;
            return c5607a;
        }
        if (c5607a.m17341c() != this.f20563a.m17341c()) {
            this.f20564b = C5635i.m17762b();
            this.f20563a = c5607a;
            return c5607a;
        }
        if (c5607a.getBuildingId() != null && !c5607a.getBuildingId().equals(this.f20563a.getBuildingId()) && !TextUtils.isEmpty(c5607a.getBuildingId())) {
            this.f20564b = C5635i.m17762b();
            this.f20563a = c5607a;
            return c5607a;
        }
        this.f20566d = c5607a.getLocationType();
        float fM17737a = C5635i.m17737a(c5607a, this.f20563a);
        float accuracy = this.f20563a.getAccuracy();
        float accuracy2 = c5607a.getAccuracy();
        float f = accuracy2 - accuracy;
        long jM17762b = C5635i.m17762b();
        long j = jM17762b - this.f20564b;
        boolean z = false;
        boolean z2 = accuracy <= 100.0f && accuracy2 > 299.0f;
        if (accuracy > 299.0f && accuracy2 > 299.0f) {
            z = true;
        }
        if (z2 || z) {
            long j2 = this.f20565c;
            if (j2 == 0) {
                this.f20565c = jM17762b;
            } else if (jM17762b - j2 > 30000) {
                this.f20564b = jM17762b;
                this.f20563a = c5607a;
                this.f20565c = 0L;
                return c5607a;
            }
            C5607a c5607aM17326b = m17326b(this.f20563a);
            this.f20563a = c5607aM17326b;
            return c5607aM17326b;
        }
        if (accuracy2 < 100.0f && accuracy > 299.0f) {
            this.f20564b = jM17762b;
            this.f20563a = c5607a;
            this.f20565c = 0L;
            return c5607a;
        }
        if (accuracy2 <= 299.0f) {
            this.f20565c = 0L;
        }
        if (fM17737a >= 10.0f || fM17737a <= 0.1d || accuracy2 <= 5.0f) {
            if (f < 300.0f) {
                this.f20564b = C5635i.m17762b();
                this.f20563a = c5607a;
                return c5607a;
            }
            if (j >= 30000) {
                this.f20564b = C5635i.m17762b();
                this.f20563a = c5607a;
                return c5607a;
            }
            C5607a c5607aM17326b2 = m17326b(this.f20563a);
            this.f20563a = c5607aM17326b2;
            return c5607aM17326b2;
        }
        if (f >= -300.0f) {
            C5607a c5607aM17326b3 = m17326b(this.f20563a);
            this.f20563a = c5607aM17326b3;
            return c5607aM17326b3;
        }
        if (accuracy / accuracy2 >= 2.0f) {
            this.f20564b = jM17762b;
            this.f20563a = c5607a;
            return c5607a;
        }
        C5607a c5607aM17326b4 = m17326b(this.f20563a);
        this.f20563a = c5607aM17326b4;
        return c5607aM17326b4;
    }

    /* JADX INFO: renamed from: b */
    private C5607a m17326b(C5607a c5607a) {
        if (C5635i.m17752a(c5607a)) {
            if (this.f20570h && C5627a.m17609a(c5607a.getTime())) {
                if (c5607a.getLocationType() == 5 || c5607a.getLocationType() == 6) {
                    c5607a.setLocationType(4);
                }
            } else {
                c5607a.setLocationType(this.f20566d);
            }
        }
        return c5607a;
    }

    /* JADX INFO: renamed from: a */
    public final void m17330a(boolean z) {
        this.f20570h = z;
    }

    /* JADX INFO: renamed from: a */
    public final AMapLocation m17327a(AMapLocation aMapLocation) {
        if (!C5635i.m17751a(aMapLocation)) {
            return aMapLocation;
        }
        long jM17762b = C5635i.m17762b() - this.f20569g;
        this.f20569g = C5635i.m17762b();
        if (jM17762b > 5000) {
            return aMapLocation;
        }
        AMapLocation aMapLocation2 = this.f20568f;
        if (aMapLocation2 == null) {
            this.f20568f = aMapLocation;
            return aMapLocation;
        }
        if (1 != aMapLocation2.getLocationType() && !GeocodeSearch.GPS.equalsIgnoreCase(this.f20568f.getProvider())) {
            this.f20568f = aMapLocation;
            return aMapLocation;
        }
        if (this.f20568f.getAltitude() == aMapLocation.getAltitude() && this.f20568f.getLongitude() == aMapLocation.getLongitude()) {
            this.f20568f = aMapLocation;
            return aMapLocation;
        }
        long jAbs = Math.abs(aMapLocation.getTime() - this.f20568f.getTime());
        if (30000 < jAbs) {
            this.f20568f = aMapLocation;
            return aMapLocation;
        }
        if (C5635i.m17737a(aMapLocation, this.f20568f) > (((this.f20568f.getSpeed() + aMapLocation.getSpeed()) * jAbs) / 2000.0f) + ((this.f20568f.getAccuracy() + aMapLocation.getAccuracy()) * 2.0f) + 3000.0f) {
            return this.f20568f;
        }
        this.f20568f = aMapLocation;
        return aMapLocation;
    }
}
