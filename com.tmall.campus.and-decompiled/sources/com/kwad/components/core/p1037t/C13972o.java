package com.kwad.components.core.p1037t;

import android.content.Context;
import android.location.LocationManager;
import androidx.core.content.ContextCompat;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.kuaishou.weapon.p887p0.C12995g;

/* JADX INFO: renamed from: com.kwad.components.core.t.o */
/* JADX INFO: loaded from: classes5.dex */
public final class C13972o {
    /* JADX INFO: renamed from: aP */
    public static boolean m64727aP(Context context) {
        try {
            LocationManager locationManager = (LocationManager) context.getSystemService("location");
            if (locationManager != null) {
                if (locationManager.isProviderEnabled(GeocodeSearch.GPS)) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: aQ */
    private static boolean m64728aQ(Context context) {
        try {
            if (ContextCompat.checkSelfPermission(context, C12995g.f54646g) != 0) {
                return ContextCompat.checkSelfPermission(context, C12995g.f54647h) == 0;
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
