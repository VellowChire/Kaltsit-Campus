package com.ubixnow.ooooo;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.kuaishou.weapon.p887p0.C12995g;
import com.ubixnow.utils.BaseUtils;
import java.util.List;
import java.util.TimeZone;

/* JADX INFO: compiled from: UGPSUtils.java */
/* JADX INFO: loaded from: classes8.dex */
public class oOOoOOO0 {
    private static oOOoOOO0 OooO00o;
    private Context OooO0O0;
    private LocationManager OooO0OO;
    private String OooO0Oo = "Asia/Shanghai";
    public double[] OooO0o0 = {0.0d, 0.0d};

    private oOOoOOO0(Context context) {
        this.OooO0O0 = context;
    }

    public static oOOoOOO0 OooO00o(Context context) {
        if (OooO00o == null) {
            OooO00o = new oOOoOOO0(context);
        }
        return OooO00o;
    }

    public static String OooO0O0() {
        TimeZone timeZone = TimeZone.getDefault();
        timeZone.getID();
        String displayName = timeZone.getDisplayName();
        timeZone.getDisplayName();
        timeZone.getRawOffset();
        return displayName;
    }

    public static long OooO0OO() {
        TimeZone timeZone = TimeZone.getDefault();
        timeZone.getID();
        timeZone.getDisplayName();
        timeZone.getDisplayName();
        return timeZone.getRawOffset();
    }

    @SuppressLint({"MissingPermission"})
    public Location OooO00o() {
        try {
            if (BaseUtils.getContext().checkSelfPermission(C12995g.f54646g) == 0 && BaseUtils.getContext().checkSelfPermission(C12995g.f54647h) == 0) {
                LocationManager locationManager = (LocationManager) this.OooO0O0.getSystemService("location");
                this.OooO0OO = locationManager;
                List<String> providers = locationManager.getProviders(true);
                if (providers.contains(GeocodeSearch.GPS) && this.OooO0OO.getLastKnownLocation(GeocodeSearch.GPS) != null) {
                    return this.OooO0OO.getLastKnownLocation(GeocodeSearch.GPS);
                }
                if (providers.contains("network") && this.OooO0OO.getLastKnownLocation("network") != null) {
                    return this.OooO0OO.getLastKnownLocation("network");
                }
                if (providers.contains("passive") && this.OooO0OO.getLastKnownLocation("passive") != null) {
                    return this.OooO0OO.getLastKnownLocation("passive");
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }
}
