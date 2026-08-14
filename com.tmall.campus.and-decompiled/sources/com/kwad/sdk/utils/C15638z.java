package com.kwad.sdk.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.kuaishou.weapon.p887p0.C12995g;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.internal.api.C15367a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15530h;
import com.kwad.sdk.utils.p1173d.C15616a;

/* JADX INFO: renamed from: com.kwad.sdk.utils.z */
/* JADX INFO: loaded from: classes5.dex */
public final class C15638z {
    private static boolean bpe;
    private static C15616a bpf = new C15616a();

    @Nullable
    /* JADX INFO: renamed from: dg */
    public static C15616a m71482dg(Context context) {
        C15616a c15616a;
        C15367a c15367aM71082Wf;
        C15616a c15616a2 = new C15616a();
        if (C15579be.readLocationDisable() && (c15367aM71082Wf = C15579be.m71082Wf()) != null) {
            c15616a2.bsT = c15367aM71082Wf;
            c15616a2.type = 1;
            return c15616a2;
        }
        if (bpe || (((c15616a = bpf) != null && c15616a.bsT != null) || context == null)) {
            return bpf;
        }
        if (!C15579be.readLocationDisable() && !((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70161ao(64L)) {
            try {
                LocationManager locationManager = (LocationManager) context.getSystemService("location");
                if (locationManager.isProviderEnabled(GeocodeSearch.GPS)) {
                    bpf.bsT = m71479a(context, locationManager);
                }
                if (bpf == null && locationManager.isProviderEnabled("network")) {
                    bpf.bsT = m71480b(context, locationManager);
                }
                if (bpf == null && locationManager.isProviderEnabled("passive")) {
                    bpf.bsT = m71481c(context, locationManager);
                }
                C15616a c15616a3 = bpf;
                c15616a3.type = 0;
                return c15616a3;
            } catch (Exception e) {
                bpe = true;
                C14994c.printStackTraceOnly(e);
            }
        }
        return null;
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: a */
    private static C15367a m71479a(Context context, LocationManager locationManager) {
        try {
            if (ContextCompat.checkSelfPermission(context, C12995g.f54646g) != 0) {
                return null;
            }
            Location lastKnownLocation = locationManager.getLastKnownLocation(GeocodeSearch.GPS);
            if (lastKnownLocation == null) {
                bpe = true;
            }
            return C15367a.m70052a(lastKnownLocation);
        } catch (Exception e) {
            bpe = true;
            C14994c.printStackTraceOnly(e);
            return null;
        }
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: b */
    private static C15367a m71480b(Context context, LocationManager locationManager) {
        try {
            if (ContextCompat.checkSelfPermission(context, C12995g.f54646g) != 0 && ContextCompat.checkSelfPermission(context, C12995g.f54647h) != 0) {
                return null;
            }
            Location lastKnownLocation = locationManager.getLastKnownLocation("network");
            if (lastKnownLocation == null) {
                bpe = true;
            }
            return C15367a.m70052a(lastKnownLocation);
        } catch (Exception e) {
            bpe = true;
            C14994c.printStackTraceOnly(e);
            return null;
        }
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: c */
    private static C15367a m71481c(Context context, LocationManager locationManager) {
        try {
            if (ContextCompat.checkSelfPermission(context, C12995g.f54647h) != 0) {
                return null;
            }
            Location lastKnownLocation = locationManager.getLastKnownLocation("passive");
            if (lastKnownLocation == null) {
                bpe = true;
            }
            return C15367a.m70052a(lastKnownLocation);
        } catch (Exception e) {
            bpe = true;
            C14994c.printStackTraceOnly(e);
            return null;
        }
    }
}
