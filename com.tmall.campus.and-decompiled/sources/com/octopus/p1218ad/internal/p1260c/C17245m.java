package com.octopus.p1218ad.internal.p1260c;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.text.TextUtils;
import com.kuaishou.weapon.p887p0.C12995g;
import com.octopus.p1218ad.Octopus;
import com.octopus.p1218ad.model.OctLocation;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: renamed from: com.octopus.ad.internal.c.m */
/* JADX INFO: compiled from: LocationInfoUtil.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17245m {
    /* JADX INFO: renamed from: a */
    public static void m75134a(Context context) {
        C17244l c17244lM75132a = C17244l.m75132a();
        try {
            OctLocation octLocation = c17244lM75132a.f63778b;
            OctLocation octLocation2 = null;
            if (c17244lM75132a.f63777a && (Octopus.getCustomController() == null || Octopus.getCustomController().isCanUseLocation())) {
                if (octLocation != null) {
                    octLocation2 = octLocation;
                } else if (context.checkCallingOrSelfPermission(C12995g.f54646g) == 0 || context.checkCallingOrSelfPermission(C12995g.f54647h) == 0) {
                    LocationManager locationManager = (LocationManager) context.getSystemService("location");
                    Iterator<String> it = locationManager.getProviders(true).iterator();
                    while (it.hasNext()) {
                        Location lastKnownLocation = locationManager.getLastKnownLocation(it.next());
                        if (lastKnownLocation != null) {
                            if (octLocation2 == null) {
                                octLocation2 = new OctLocation(lastKnownLocation.getLongitude(), lastKnownLocation.getLatitude(), 0, lastKnownLocation.getTime());
                            } else if (lastKnownLocation.getTime() > octLocation2.getTime()) {
                                octLocation2 = new OctLocation(lastKnownLocation.getLongitude(), lastKnownLocation.getLatitude(), 0, lastKnownLocation.getTime());
                            }
                        }
                    }
                } else {
                    String strM75143b = C17247o.m75143b(context, "location");
                    if (!TextUtils.isEmpty(strM75143b) && !strM75143b.equals("{}")) {
                        octLocation2 = (OctLocation) C17243k.m75115a(strM75143b, OctLocation.class);
                    }
                }
            }
            if (Octopus.getCustomController() != null && Octopus.getCustomController().getLocation() != null) {
                OctLocation location = Octopus.getCustomController().getLocation();
                if (octLocation2 == null || location.getTime() > octLocation2.getTime()) {
                    octLocation2 = location;
                }
            }
            if (octLocation2 == null || octLocation2 == octLocation) {
                return;
            }
            if (c17244lM75132a.m75133b() <= -1) {
                c17244lM75132a.f63778b = octLocation2;
            } else {
                String str = "%." + c17244lM75132a.m75133b() + "f";
                Locale locale = Locale.US;
                c17244lM75132a.f63778b = new OctLocation(Double.parseDouble(String.format(locale, str, Double.valueOf(octLocation2.getLongitude()))), Double.parseDouble(String.format(locale, str, Double.valueOf(octLocation2.getLatitude()))), 0, octLocation2.getTime());
            }
            String strM75117a = C17243k.m75117a(c17244lM75132a.f63778b);
            if (TextUtils.isEmpty(strM75117a) || strM75117a.equals("{}")) {
                return;
            }
            C17247o.m75138a(context, "location", strM75117a);
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
    }
}
